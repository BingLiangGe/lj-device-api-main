package com.lj.iot.device.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.google.common.collect.Lists;
import com.lj.iot.common.base.dto.ThingModel;
import com.lj.iot.common.base.dto.ThingModelProperty;
import com.lj.iot.common.base.enums.AppPlatEnum;
import com.lj.iot.common.base.vo.CommonResultVo;
import com.lj.iot.common.base.vo.PlatDeviceVo;
import com.lj.iot.common.mqtt.client.core.MQTT;
import com.lj.iot.common.util.ValidUtils;
import com.lj.iot.device.entity.Device;
import com.lj.iot.device.entity.PlatDevice;
import com.lj.iot.device.entity.PlatDeviceExt;
import com.lj.iot.device.enums.SignalEnum;
import com.lj.iot.device.mapper.DeviceMapper;
import com.lj.iot.device.mapper.PlatDeviceMapper;
import com.lj.iot.device.service.BizDeviceService;
import com.lj.iot.device.service.IPlatDeviceExtService;
import com.lj.iot.device.service.IPlatDeviceService;
import com.lj.iot.feign.device.dto.*;
import com.lj.iot.feign.device.enums.ServiceMethodEnum;
import com.lj.iot.feign.device.form.CallServiceRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 设备相关业务
 *
 * @author tyj
 * @date 2024-3-7 15:45:39
 */
@Slf4j
@Service
public class BizDeviceServiceImpl implements BizDeviceService {

    @Resource
    private IPlatDeviceService platDeviceService;

    @Resource
    private DeviceMapper deviceMapper;

    @Resource
    private PlatDeviceMapper platDeviceMapper;

    @Autowired
    private IPlatDeviceExtService platDeviceExtService;


    @Override
    public CommonResultVo<DeviceDto> getDeviceById(String deviceId) {
        PlatDevice platDevice = platDeviceService.getOne(new QueryWrapper<>(PlatDevice.builder()
                .deviceId(deviceId).build()));

        DeviceDto deviceDto = DeviceDto.builder().build();

        BeanUtils.copyProperties(platDevice, deviceDto);
        return CommonResultVo.SUCCESS(deviceDto);
    }

    @Override
    public CommonResultVo<String> updatePlateDeviceStatus(UpdatePlateDeviceStatusDto updatePlateDeviceStatusDto) {

        PlatDevice platDevice = PlatDevice.builder()
                .status(updatePlateDeviceStatusDto.getStatus())
                .build();

        if (updatePlateDeviceStatusDto.getStatusTime() != null) {
            platDevice.setStatusTime(new Date());
        }

        if (updatePlateDeviceStatusDto.getDownTime() != null) {
            platDevice.setUpdateTime(new Date());
        }

        platDeviceService.update(platDevice,
                new UpdateWrapper<>(PlatDevice.builder().build()).in("device_id", updatePlateDeviceStatusDto.getDeviceIds()));

        return CommonResultVo.SUCCESS();
    }

    @Override
    public CommonResultVo<String> saveTogetherProperties(SaveTogetherPropertiesDto saveTogetherPropertiesDto) {

        ThingModel changeThingModel = saveTogetherPropertiesDto.getThingmodel().toJavaObject(ThingModel.class);

        saveChangeThingModel(PlatDevice.builder()
                .physicalDeviceId(saveTogetherPropertiesDto.getPhysicalDeviceId())
                .productId(saveTogetherPropertiesDto.getProductId()).build(), changeThingModel);
        return CommonResultVo.SUCCESS();
    }


    public void saveChangeThingModel(PlatDevice userDevice, ThingModel changeThingModel) {
        List<PlatDevice> userDeviceList = platDeviceService.list(new QueryWrapper<>(PlatDevice.builder()
                .physicalDeviceId(userDevice.getPhysicalDeviceId())
                .build()));
        //窗帘特殊处理
        if (userDevice.getProductId().equals("10623229")) {
            List<ThingModelProperty> properties = changeThingModel.getProperties();
            for (int i = 0; i < properties.size(); i++) {
                if (properties.get(i).getIdentifier().equals("powerstate")) {
                    if (properties.get(i).getValue().equals("2")) {
                        properties.get(i).setValue("0");
                    }
                }
            }
        }
        //实设备和虚设备都修改
        for (PlatDevice device : userDeviceList) {
            ThingModel thingModel = device.getThingModel();

            if (ThingModel.thingModelPropertyCopy(changeThingModel, thingModel)) {
                try {
                    platDeviceService.updateById(PlatDevice.builder()
                            .deviceId(device.getDeviceId())
                            .thingModel(thingModel)
                            .build());


                } catch (Exception e) {
                    log.error("UserDeviceServiceImpl.saveChangeThingModel", e);
                }
            }
        }
    }

    @Override
    public CommonResultVo<DeviceInfoDto> getDeviceInfo(String deviceId) {
        return CommonResultVo.SUCCESS(deviceMapper.getDeviceInfo(deviceId));
    }

    @Override
    public CommonResultVo<String> removeDevice(String appId, String deviceId) {
        ValidUtils.isNullThrow(appId, "appid缺失");
        ValidUtils.isNullThrow(deviceId, "deviceId缺失");

        // 查询绑定设备信息
        PlatDevice platDevice = platDeviceService.getOne(new QueryWrapper<>(PlatDevice.builder()
                .appId(appId)
                .deviceId(deviceId).build()));

        platDeviceExtService.remove(new QueryWrapper<>(PlatDeviceExt.builder()
                .deviceId(deviceId).build()));

        ValidUtils.isNullThrow(platDevice, "设备不存在");
        ValidUtils.isTrueThrow(platDevice.getSignalType().equals(SignalEnum.INVENTED.getCode()) && platDevice.getPhysicalDeviceId().equals(platDevice.getMasterDeviceId()), "主控的灯不允许删除，如果非要删除请删除对应主控");

        //可能有虚设备
        List<PlatDevice> userDeviceList = platDeviceService.list(new QueryWrapper<>(PlatDevice.builder().physicalDeviceId(platDevice.getDeviceId()).build()));
        //控制器子设备集合
        List<PlatDevice> controlUserDeviceList = platDeviceService.list(new QueryWrapper<>(PlatDevice.builder().controlDeviceId(platDevice.getDeviceId()).build()));

        userDeviceList.addAll(controlUserDeviceList);

        // 批量删除数据通过iD
        platDeviceService.removeBatchByIds(userDeviceList);

        return CommonResultVo.SUCCESS();
    }

    @Override
    public CommonResultVo<String> editDevice(String appId, PlatDeviceDto dto) {
        ValidUtils.isNullThrow(appId, "appid缺失");
        ValidUtils.isNullThrow(dto.getDeviceId(), "deviceId缺失");

        // 查询设备信息
        PlatDevice platDevice = platDeviceService.getOne(new QueryWrapper<>(PlatDevice.builder()
                .appId(appId)
                .deviceId(dto.getDeviceId()).build()));

        ValidUtils.isNullThrow(platDevice, "设备不存在");

        // 编辑数据
        platDeviceMapper.update(PlatDevice.builder()
                .deviceId(dto.getDeviceId())
                .id(platDevice.getId())
                .productId(dto.getProductId())
                .deviceName(dto.getDeviceName())
                .customName(dto.getCustomName())
                .signalType(dto.getSignalType())
                .masterDeviceId(dto.getMasterDeviceId())
                .masterProductId(dto.getMasterProductId())
                .parentId(dto.getParentId())
                .physicalDeviceId(dto.getPhysicalDeviceId())
                .realProductType(dto.getRealProductType())
                .productType(dto.getProductType())
                .topProductType(dto.getTopProductType())
                .thingModel(dto.getThingModel())
                .hardWareVersion(dto.getHardWareVersion())
                .softWareVersion(dto.getSoftWareVersion())
                .bluetoothVersion(dto.getBluetoothVersion())
                .appId(appId)
                .imagesUrl(dto.getImagesUrl())
                .build(), new UpdateWrapper<>(PlatDevice.builder()
                .deviceId(dto.getDeviceId())
                .build()));

        if ("gatway_872".equals(platDevice.getProductType()) && "gatway".equals(platDevice.getTopProductType())) {

            platDeviceExtService.update(PlatDeviceExt.builder()
                    .deviceId(dto.getDeviceId())
                    .homeId(dto.getHomeId())
                    .roomId(dto.getRoomId())
                    .roomName(dto.getRoomName())
                    .build(), new QueryWrapper<>(PlatDeviceExt.builder()
                    .deviceId(dto.getDeviceId()).build()));
        }

        return CommonResultVo.SUCCESS();
    }

    @Transactional
    @Override
    public CommonResultVo<String> addMasterDevice(AddMasterDto addMasterDto) {

        ValidUtils.isNullThrow(addMasterDto.getAppId(), "appid缺失");

        // 循环遍历子设备
        for (PlatDeviceDto dto : addMasterDto.getPlatDeviceDtoList()) {
            // 设备已存在
            if (!platDeviceService.list(new QueryWrapper<>(PlatDevice.builder()
                    .deviceId(dto.getDeviceId()).build())).isEmpty()) {
                return CommonResultVo.FAILURE_MSG("设备已被绑定");
            }
        }

        // 循环遍历子设备
        for (PlatDeviceDto dto : addMasterDto.getPlatDeviceDtoList()) {

            PlatDevice platDevice = PlatDevice.builder()
                    .deviceId(dto.getDeviceId())
                    .productId(dto.getProductId())
                    .deviceName(dto.getDeviceName())
                    .customName(dto.getCustomName())
                    .signalType(dto.getSignalType())
                    .masterDeviceId(dto.getMasterDeviceId())
                    .masterProductId(dto.getMasterProductId())
                    .parentId(dto.getParentId())
                    .modelId(dto.getModelId())
                    .physicalDeviceId(dto.getPhysicalDeviceId())
                    .realProductType(dto.getRealProductType())
                    .productType(dto.getProductType())
                    .topProductType(dto.getTopProductType())
                    .thingModel(dto.getThingModel())
                    .appId(addMasterDto.getAppId())
                    .imagesUrl(dto.getImagesUrl())
                    .build();

            platDeviceService.save(platDevice);

            if ("gatway_872".equals(dto.getProductType()) && "gatway".equals(dto.getTopProductType())) {

                if (AppPlatEnum.INTELLIGENCE_APP_ID.equals(addMasterDto.getAppId())) {
                    platDeviceExtService.save(PlatDeviceExt.builder()
                            .deviceId(dto.getDeviceId())
                            .platDeviceId(platDevice.getId())
                            .homeId(dto.getHomeId())
                            .roomId(dto.getRoomId())
                            .roomName(dto.getRoomName())
                            .phoneNumber(addMasterDto.getPhoneNumber())
                            .userName(addMasterDto.getUserName())
                            .build());
                } else {
                    platDeviceExtService.save(PlatDeviceExt.builder()
                            .deviceId(dto.getDeviceId())
                            .platDeviceId(platDevice.getId())
                            .homeId(dto.getHomeId())
                            .roomId(dto.getRoomId())
                            .roomName(addMasterDto.getHomeName())
                            .phoneNumber(addMasterDto.getPhoneNumber())
                            .userName(addMasterDto.getUserName())
                            .build());
                }

            }

        }

        return CommonResultVo.SUCCESS();
    }

    @Override
    public CommonResultVo<DeviceDto> deviceInfo(String appId, String deviceId) {


        Device deviceDB = deviceMapper.selectById(deviceId);

        ValidUtils.isNullThrow(deviceDB, "未知的三元组");

        if (!"213350486".equals(deviceDB.getProductId())) {
            return CommonResultVo.SUCCESS(deviceMapper.deviceInfo(null, deviceId, null));
        }

        if ("213350486".equals(deviceDB.getProductId()) && deviceDB.getAppId() == null) {
            return CommonResultVo.SUCCESS(deviceMapper.deviceInfo(null, deviceId, null));
        }

        ValidUtils.isNullThrow(appId, "appid缺失");

        DeviceDto deviceDto = deviceMapper.deviceInfo(appId, deviceId, null);


        ValidUtils.isNullThrow(deviceDto, "三元组不存在");

        return CommonResultVo.SUCCESS(deviceDto);
    }

    @Override
    public CommonResultVo<DeviceDto> findBySecret(String appId, String secret) {
        ValidUtils.isNullThrow(appId, "appid缺失");
        return CommonResultVo.SUCCESS(deviceMapper.deviceInfo(appId, null, secret));
    }

    @Override
    public CommonResultVo activation(String appId, String deviceId) {
        ValidUtils.isNullThrow(appId, "appid缺失");

        // 编辑设备
        deviceMapper.updateById(Device.builder()
                .id(deviceId)
                .status(1).build());
        return CommonResultVo.SUCCESS();
    }

    @Override
    public CommonResultVo<DeviceBaseDto> deviceBaseInfo(DeviceBaseDto deviceBaseDto) {
        ValidUtils.isNullThrow(deviceBaseDto.getAppId(), "appid缺失");
        return CommonResultVo.SUCCESS(deviceMapper.deviceBaseInfo(deviceBaseDto));
    }

    @Override
    public CommonResultVo<Map<String, DeviceDto>> batchDeviceInfo(String appId, String deviceIds) {
        ValidUtils.isNullThrow(appId, "appid缺失");
        String[] deviceIdArray = deviceIds.split(",");
        Map<String, DeviceDto> respMap = new HashMap<>();

        // 组装响应数据格式
        for (String deviceId : deviceIdArray) {
            respMap.put(deviceId, deviceMapper.deviceInfo(appId, deviceId, null));
        }

        return CommonResultVo.SUCCESS(respMap);
    }

    @Override
    public CommonResultVo<String> callService(CallServiceRequest form) {

        if (ServiceMethodEnum.TOPOLOGY_NO_EXIST.equals(form.getMethod())) {
            JSONObject paramJson = JSONObject.parseObject(form.getParams().toString()).getJSONObject("data");
            form.setDeviceId(paramJson.getString("deviceId"));
            form.setProductId(paramJson.getString("productId"));
        }

        String topic = handlerTopic("sys/%s/%s" + form.getMethod().getTopic(), form.getProductId(), form.getDeviceId());
        ValidUtils.isNullThrow(form.getAppId(), "appid缺失");
        String data = null;
        if (form.getMethod().getTopic().indexOf("/property/set") > -1) {
            ValidUtils.isNullThrow(form.getDeviceId(), "device id缺失");

            // 查询设备是否存在
            PlatDevice platDevice = platDeviceMapper.selectOne(new QueryWrapper<>(PlatDevice.builder()
                    .appId(form.getAppId())
                    .deviceId(form.getDeviceId()).build()));

            // 环境不匹配
            if (!form.getAppId().equals(platDevice.getAppId())) {
                return CommonResultVo.FAILURE_MSG("环境匹配失败");
            }

            ValidUtils.isNullThrow(platDevice, "设备未绑定");
            ValidUtils.isTrueThrow(platDevice.getStatus() == 0, "主控设备已离线");

        }


        data = new String(form.getParams().toString());

        if (data.contains("\\")) {
            data = data.replaceAll("\\\\", "");
        }

        log.info("Mqtt-Send:" + topic + "  data=" + data);

        // 发送MQTT消息
        MQTT.publish(topic, data);
        return CommonResultVo.SUCCESS();
    }

    @Override
    public CommonResultVo<PlatDeviceVo> platDeviceInfo(DeviceDto deviceDto) {
        return CommonResultVo.SUCCESS(platDeviceMapper.platDeviceInfo(deviceDto));
    }

    @Override
    public CommonResultVo<List<DeviceDto>> deviceList(DeviceDto deviceDto) {
        ValidUtils.isNullThrow(deviceDto.getAppId(), "appid缺失");
        return CommonResultVo.SUCCESS(platDeviceMapper.deviceList(deviceDto));
    }

    // 消息头转换
    public static String handlerTopic(String topic, String productId, String deviceId) {
        return String.format(topic, productId, deviceId);
    }
}

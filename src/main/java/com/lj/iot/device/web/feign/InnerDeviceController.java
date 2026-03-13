package com.lj.iot.device.web.feign;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.lj.iot.common.base.vo.CommonResultVo;
import com.lj.iot.common.base.vo.PlatDeviceVo;
import com.lj.iot.device.entity.Device;
import com.lj.iot.device.service.BizDeviceService;
import com.lj.iot.device.service.IApiConfigService;
import com.lj.iot.device.service.IPlatDeviceService;
import com.lj.iot.device.service.IUserDeviceMeshKeyService;
import com.lj.iot.feign.device.DeviceApiFeignClient;
import com.lj.iot.feign.device.dto.*;
import com.lj.iot.feign.device.form.AddSubDeviceyRequest;
import com.lj.iot.feign.device.form.CallServiceRequest;
import com.lj.iot.feign.device.form.RemoveSubDeviceRequest;
import com.lj.iot.feign.device.form.SetPropertyRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * 设备控制实现
 *
 * @author tyj
 * @date 2024-3-4 17:13:50
 */
@Slf4j
@RestController
@RequiredArgsConstructor
public class InnerDeviceController implements DeviceApiFeignClient {

    @Resource
    private BizDeviceService deviceService;

    @Resource
    private IApiConfigService apiConfigService;

    @Resource
    private IPlatDeviceService platDeviceService;


    @Override
    public CommonResultVo<DeviceDto> getDeviceById(String deviceId) {
        return deviceService.getDeviceById(deviceId);
    }

    @Override
    public CommonResultVo<String> updatePlateDeviceStatus(UpdatePlateDeviceStatusDto updatePlateDeviceStatusDto) {
        return deviceService.updatePlateDeviceStatus(updatePlateDeviceStatusDto);
    }

    /**
     * 保存thingmodel数据
     * @param saveTogetherPropertiesDto
     * @return
     */
    @Override
    public CommonResultVo<String> saveTogetherProperties(SaveTogetherPropertiesDto saveTogetherPropertiesDto) {
        return deviceService.saveTogetherProperties(saveTogetherPropertiesDto);
    }

    /**
     * 查询三元组信息
     * @param deviceId
     * @return
     */
    @Override
    public CommonResultVo<DeviceInfoDto> getDeviceInfo(String deviceId) {
        return deviceService.getDeviceInfo(deviceId);
    }

    @Override
    public CommonResultVo<String> savePlatDevice(String appId, PlatDeviceDto dto) {
        return null;
    }

    @Override
    public CommonResultVo<String> batchSavePlatDevice(String appId, List<PlatDeviceDto> dtos) {
        return null;
    }

    @Override
    public CommonResultVo<String> editPlatDevice(String appId, PlatDeviceDto dto) {
        return deviceService.editDevice(appId,dto);
    }

    /**
     * 编辑设备
     *
     * @param appId
     * @return
     */
    /*@Override
    public CommonResultVo<String> editDevice(String appId, PlatDeviceDto dto) {
        return deviceService.editDevice(appId, dto);
    }*/

    @Override
    public CommonResultVo updatePlatDevice(String appId, UpdateWrapper updateWrapper) {
        updateWrapper.eq("app_id", appId);
        platDeviceService.update(updateWrapper);
        return CommonResultVo.SUCCESS();
    }

    /**
     * 删除设备
     *
     * @param appId
     * @param deviceId
     * @return
     */
    @Override
    public CommonResultVo<String> removeDevice(String appId, String deviceId) {
        return deviceService.removeDevice(appId, deviceId);
    }

    /**
     * 增加主控设备
     *
     * @param addMasterDto
     * @return
     */
    @Override
    public CommonResultVo<String> addMasterDevice(AddMasterDto addMasterDto) {
        return deviceService.addMasterDevice(addMasterDto);
    }

    /**
     * 设备详情
     *
     * @param appId
     * @param deviceId
     * @return
     */
    @Override
    public CommonResultVo<DeviceDto> deviceInfo(String appId, String deviceId) {
        return deviceService.deviceInfo(appId, deviceId);
    }

    /**
     * 查找设备通过秘钥
     *
     * @param appId
     * @param secret
     * @return
     */
    @Override
    public CommonResultVo<DeviceDto> findBySecret(String appId, String secret) {
        return deviceService.findBySecret(appId, secret);
    }

    /**
     * MESH 设备激活
     *
     * @param appId
     * @param deviceId
     * @return
     */
    @Override
    public CommonResultVo activation(String appId, String deviceId) {
        return deviceService.activation(appId, deviceId);
    }

    /**
     * 设备base详情
     *
     * @param deviceBaseDto
     * @return
     */
    @Override
    public CommonResultVo<DeviceBaseDto> deviceBaseInfo(DeviceBaseDto deviceBaseDto) {
        return deviceService.deviceBaseInfo(deviceBaseDto);
    }

    /**
     * 批量查询设备详情
     *
     * @param appId
     * @param deviceIds
     * @return
     */
    @Override
    public CommonResultVo<Map<String, DeviceDto>> batchDeviceInfo(String appId, String deviceIds) {
        return deviceService.batchDeviceInfo(appId, deviceIds);
    }

    // todo 废弃_重复
    @Override
    public CommonResultVo<List<DeviceDto>> subDeviceList(String appId, String gatewayDeviceId) {
        return CommonResultVo.SUCCESS();
    }

    // todo 废弃_重复
    @Override
    public CommonResultVo<String> getProperty(String appId, String deviceId, String keys) {
        return CommonResultVo.SUCCESS();
    }

    /**
     * 控制指令下发
     *
     * @param form
     * @return
     */
    @Override
    public CommonResultVo<String> callService(CallServiceRequest form) {
        return deviceService.callService(form);
    }

    // todo 废弃_重复
    @Override
    public CommonResultVo<String> setProperty(SetPropertyRequest form) {
        return CommonResultVo.SUCCESS();
    }

    /**
     * 增加子设备
     *
     * @param form
     * @return
     */
    @Override
    public CommonResultVo addSubDevice(AddSubDeviceyRequest form) {
        return CommonResultVo.SUCCESS();
    }

    /**
     * 删除子设备
     *
     * @param form
     * @return
     */
    @Override
    public CommonResultVo removeSubDevice(RemoveSubDeviceRequest form) {
        return CommonResultVo.SUCCESS();
    }

    /**
     * 绑定设备详情
     *
     * @param deviceDto
     * @return
     */
    @Override
    public CommonResultVo<PlatDeviceVo> platDeviceInfo(DeviceDto deviceDto) {
        return deviceService.platDeviceInfo(deviceDto);
    }

    // todo 废弃_重复
    @Override
    public CommonResultVo<DeviceDto> saveDevice(DeviceDto deviceDto) {
        return CommonResultVo.SUCCESS();
    }

    /**
     * 设备列表
     *
     * @param deviceDto
     * @return
     */
    @Override
    public CommonResultVo<List<DeviceDto>> deviceList(DeviceDto deviceDto) {
        return deviceService.deviceList(deviceDto);
    }

    /**
     * api推送链接数据列表
     *
     * @return
     */
    @Override
    public CommonResultVo<List<ApiConfigDto>> apiConfigList() {
        return apiConfigService.apiConfigList();
    }

    // todo 废弃_重复
    @Override
    public CommonResultVo<DeviceDto> updateDevice(DeviceDto deviceDto) {
        return CommonResultVo.SUCCESS();
    }
}

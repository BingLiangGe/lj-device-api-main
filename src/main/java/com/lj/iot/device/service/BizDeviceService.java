package com.lj.iot.device.service;

import com.lj.iot.common.base.vo.CommonResultVo;
import com.lj.iot.common.base.vo.PlatDeviceVo;
import com.lj.iot.feign.device.dto.*;
import com.lj.iot.feign.device.form.CallServiceRequest;

import java.util.List;
import java.util.Map;

/**
 * 设备表
 */
public interface BizDeviceService {

    CommonResultVo<DeviceDto> getDeviceById(String deviceId);

    CommonResultVo<String> updatePlateDeviceStatus(UpdatePlateDeviceStatusDto updatePlateDeviceStatusDto);

    CommonResultVo<String> saveTogetherProperties(SaveTogetherPropertiesDto saveTogetherPropertiesDto);

    CommonResultVo<DeviceInfoDto> getDeviceInfo(String deviceId);

    CommonResultVo<String> removeDevice(String appId, String deviceId);

    CommonResultVo<String> editDevice(String appId, PlatDeviceDto dto);


    CommonResultVo<String> addMasterDevice(AddMasterDto addMasterDto);

    CommonResultVo<DeviceDto> deviceInfo(String appId, String deviceId);


    CommonResultVo<DeviceDto> findBySecret(String appId, String secret);


    CommonResultVo activation(String appId, String deviceId);


    CommonResultVo<DeviceBaseDto> deviceBaseInfo(DeviceBaseDto deviceBaseDto);

    CommonResultVo<Map<String, DeviceDto>> batchDeviceInfo(String appId, String deviceIds);


    CommonResultVo<String> callService(CallServiceRequest form);


    CommonResultVo<PlatDeviceVo> platDeviceInfo(DeviceDto deviceDto);

    CommonResultVo<List<DeviceDto>> deviceList(DeviceDto deviceDto);
}

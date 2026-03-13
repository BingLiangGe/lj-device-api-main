package com.lj.iot.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lj.iot.device.entity.Device;
import com.lj.iot.feign.device.dto.DeviceBaseDto;
import com.lj.iot.feign.device.dto.DeviceDto;
import com.lj.iot.feign.device.dto.DeviceInfoDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 操作 device 表的 Mapper 接口
 *
 * @author geliangbin
 */
@Mapper
public interface DeviceMapper extends BaseMapper<Device> {

    DeviceDto deviceInfo(@Param("appId") String appId, @Param("deviceId") String deviceId, @Param("secret") String secret);

    @Select("SELECT d.id as device_id,d.`batch_code`,d.`product_id`,d.`status`,d.`create_time`,d.`app_id` FROM device d where d.id=#{deviceId}")
    DeviceInfoDto getDeviceInfo(String deviceId);

    DeviceBaseDto deviceBaseInfo(@Param("dto") DeviceBaseDto deviceBaseDto);
}

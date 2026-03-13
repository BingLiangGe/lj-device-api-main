package com.lj.iot.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lj.iot.common.base.vo.CommonResultVo;
import com.lj.iot.common.base.vo.PlatDeviceVo;
import com.lj.iot.device.entity.PlatDevice;
import com.lj.iot.feign.device.dto.DeviceBaseDto;
import com.lj.iot.feign.device.dto.DeviceDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 操作 plat_device 表的 Mapper 接口
 * @author Administrator
 */
@Mapper
public interface PlatDeviceMapper extends BaseMapper<PlatDevice> {
  PlatDeviceVo platDeviceInfo(@Param("dto") DeviceDto deviceDto);

    List<DeviceDto> deviceList(@Param("dto") DeviceDto deviceDto);
}

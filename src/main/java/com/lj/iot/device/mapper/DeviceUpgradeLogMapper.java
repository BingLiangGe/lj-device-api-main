package com.lj.iot.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lj.iot.device.entity.DeviceUpgradeLog;
import org.apache.ibatis.annotations.Mapper;

/**
 * 操作 device_upgrade_log 表的 Mapper 接口
 */
@Mapper
public interface DeviceUpgradeLogMapper extends BaseMapper<DeviceUpgradeLog> {

}
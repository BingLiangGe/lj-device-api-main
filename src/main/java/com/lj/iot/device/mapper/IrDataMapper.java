package com.lj.iot.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lj.iot.device.entity.IrData;
import org.apache.ibatis.annotations.Mapper;

/**
 * 操作 ir_data 表的 Mapper 接口
 */
@Mapper
public interface IrDataMapper extends BaseMapper<IrData> {

}
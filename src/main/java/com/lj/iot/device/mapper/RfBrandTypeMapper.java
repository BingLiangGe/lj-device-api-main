package com.lj.iot.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import com.lj.iot.device.entity.RfBrandType;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 射频产品和设备类型关联表 Mapper 接口
 * </p>
 *
 * @author xm
 * @since 2022-08-15
 */
@Mapper
public interface RfBrandTypeMapper extends BaseMapper<RfBrandType> {


}

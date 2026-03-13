package com.lj.iot.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lj.iot.device.dto.BrandTypeDto;
import com.lj.iot.device.entity.IrBrandType;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author xm
 * @since 2022-09-20
 */
public interface IrBrandTypeMapper extends BaseMapper<IrBrandType> {

    List<IrBrandType> listByDeviceTypeId(@Param("deviceTypeId") Long deviceTypeId, @Param("appId") String appId);
}

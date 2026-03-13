package com.lj.iot.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lj.iot.device.entity.IrModel;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 * Mapper 接口
 * </p>
 *
 * @author xm
 * @since 2022-09-20
 */
@Mapper
public interface IrModelMapper extends BaseMapper<IrModel> {

    List<IrModel> getIrDataDjiAirContr();
}

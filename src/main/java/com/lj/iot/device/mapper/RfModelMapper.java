package com.lj.iot.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.lj.iot.common.base.dto.PageDto;
import com.lj.iot.device.entity.RfModel;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 *
 * 射频设备型号表 Mapper 接口
 *
 *
 * @author xm
 * @since 2022-07-13
 */

@Mapper
public interface RfModelMapper extends BaseMapper<RfModel> {

}

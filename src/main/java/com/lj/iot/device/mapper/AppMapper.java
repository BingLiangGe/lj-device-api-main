package com.lj.iot.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lj.iot.device.entity.App;
import org.apache.ibatis.annotations.Mapper;

/**
 * 操作 app 表的 Mapper 接口
 */
@Mapper
public interface AppMapper extends BaseMapper<App> {

}

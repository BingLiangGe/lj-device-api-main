package com.lj.iot.device.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lj.iot.common.base.vo.CommonResultVo;
import com.lj.iot.device.entity.ApiConfig;
import com.lj.iot.feign.device.dto.ApiConfigDto;

import java.util.List;

public interface ApiConfigMapper extends BaseMapper<ApiConfig> {


    List<ApiConfigDto> apiConfigList();
}

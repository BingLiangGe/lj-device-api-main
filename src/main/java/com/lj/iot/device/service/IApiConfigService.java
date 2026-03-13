package com.lj.iot.device.service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.service.IService;
import com.lj.iot.common.base.vo.CommonResultVo;
import com.lj.iot.device.entity.ApiConfig;
import com.lj.iot.feign.device.dto.ApiConfigDto;

import java.util.List;

/**
 * <p>
 *  服务配置
 * </p>
 *
 * @author tyj
 * @since 2023-7-10 15:34:58
 */
public interface IApiConfigService extends IService<ApiConfig> {


    CommonResultVo<List<ApiConfigDto>> apiConfigList();

    /**
     * 第三方统一发送如入口
     * @param params
     */
    void sendApiConfigData(JSONObject params,String pathLast);
}

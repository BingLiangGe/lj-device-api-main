package com.lj.iot.device.web.feign;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.lj.iot.common.base.vo.CommonResultVo;
import com.lj.iot.device.entity.AirControlWord;
import com.lj.iot.device.mapper.AirControlWordMapper;
import com.lj.iot.feign.device.AirControlWordApiFeignClient;
import com.lj.iot.feign.device.dto.AirControlWordDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@Slf4j
@RestController
@RequiredArgsConstructor
public class InnerAirControlWordController implements AirControlWordApiFeignClient {

    @Resource
    private AirControlWordMapper mapper;

    @Override
    public CommonResultVo<AirControlWordDto> getAirControlWord(String piny) {
        AirControlWord airControlWord = mapper.selectOne(new QueryWrapper<>(AirControlWord.builder()
                .pinyin(piny).build()));
        if (ObjectUtil.isNull(airControlWord)) {
            return CommonResultVo.FAILURE_MSG("找不到该信息");
        }
        return CommonResultVo.SUCCESS(AirControlWordDto.builder()
                .cnName(airControlWord.getCnName())
                .deviceType(airControlWord.getDeviceType())
                .pinyin(airControlWord.getPinyin())
                .keyCode(airControlWord.getKeyCode())
                .value(airControlWord.getValue()).build());
    }

    @Override
    public CommonResultVo<AirControlWordDto> airControlWordInfo(String keyWord, String appId) {
        return null;
    }
}

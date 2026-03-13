package com.lj.iot.device.web.feign;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;

import java.util.ArrayList;
import java.util.List;

import com.lj.iot.common.base.vo.CommonResultVo;
import com.lj.iot.feign.device.dto.RfBrandTypeDto;
import com.lj.iot.feign.device.RfBrandTypeApiFeignClient;
import com.lj.iot.device.entity.RfBrandType;
import com.lj.iot.device.service.IRfBrandTypeService;


@Slf4j
@RestController
@RequiredArgsConstructor
public class InnerRfBrandTypeController implements RfBrandTypeApiFeignClient {

    @Autowired
    private IRfBrandTypeService brandTypeService;

    @Override
    public CommonResultVo<List<RfBrandTypeDto>> rfBrandTypeInfo(Long deviceTypeId, String appId) {
        log.info("开始获取RF品牌类型信息，设备类型ID: {}, 应用程序ID: {}", deviceTypeId, appId);
        try {
            // 查询RF品牌类型列表
            List<RfBrandType> rfBrandTypes = brandTypeService.list(new QueryWrapper<>(RfBrandType.builder()
                    .deviceTypeId(deviceTypeId).build()).orderByAsc("first_letter"));

            // 创建用于存储转换后的DTO列表
            List<RfBrandTypeDto> rfBrandTypeDtos = new ArrayList<>();

            // 遍历RF品牌类型列表，进行转换
            for (RfBrandType rfBrandType : rfBrandTypes) {
                RfBrandTypeDto rfBrandTypeDto = new RfBrandTypeDto();
                // 使用BeanUtils进行属性拷贝
                BeanUtils.copyProperties(rfBrandType, rfBrandTypeDto);
                // 将转换后的DTO对象添加到DTO列表中
                rfBrandTypeDtos.add(rfBrandTypeDto);
            }

            // 返回通用结果对象
            return CommonResultVo.SUCCESS(rfBrandTypeDtos);
        } catch (Exception e) {
            log.error("获取RF品牌类型信息时出现异常: {}", e.getMessage());
            return CommonResultVo.FAILURE_MSG("获取RF品牌类型信息时出现异常");
        }
    }

    @Override
    public CommonResultVo<List<RfBrandTypeDto>> rfBrandTypeList(Long brandId, String appId) {
        try {
            // 判断参数是否为空
            if (brandId == null || appId == null) {
                log.warn("参数 brandId 或 appId 为空");
                return CommonResultVo.FAILURE_MSG("参数 brandId 或 appId 为空");
            }

            QueryWrapper<RfBrandType> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("brand_id", brandId)
                    .eq("app_id", appId);
            List<RfBrandType> rfBrandTypeList = brandTypeService.list(queryWrapper);

            // 转换为DTO对象列表
            List<RfBrandTypeDto> rfBrandTypeDtoList = new ArrayList<>();
            for (RfBrandType rfBrandType : rfBrandTypeList) {
                RfBrandTypeDto rfBrandTypeDto = new RfBrandTypeDto();
                BeanUtils.copyProperties(rfBrandType, rfBrandTypeDto);
                rfBrandTypeDtoList.add(rfBrandTypeDto);
            }
            // 判断列表是否为空
            if (rfBrandTypeDtoList.isEmpty()) {
                // 记录警告日志
                log.warn("RF品牌类型信息列表为空，brandId: {}, appId: {}", brandId, appId);
                return CommonResultVo.FAILURE_MSG("RF品牌类型信息列表为空");
            }
            // 记录日志
            log.info("成功获取RF品牌类型信息列表，brandId: {}, appId: {}", brandId, appId);
            return CommonResultVo.SUCCESS(rfBrandTypeDtoList);
        } catch (Exception e) {
            // 记录异常日志
            log.error("获取RF品牌类型信息时出现异常", e);
            return CommonResultVo.FAILURE_MSG("获取RF品牌类型信息时出现异常");
        }
    }
}

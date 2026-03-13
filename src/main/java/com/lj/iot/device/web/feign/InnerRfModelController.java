package com.lj.iot.device.web.feign;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.lj.iot.common.base.vo.CommonResultVo;
import com.lj.iot.device.entity.RfModel;
import com.lj.iot.device.service.RfModelService;
import com.lj.iot.feign.device.RfModelApiFeignClient;
import com.lj.iot.feign.device.dto.RfModelDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
public class InnerRfModelController implements RfModelApiFeignClient {

    /**
     * RfModelService 的注入
     */
    @Resource
    private RfModelService modelService;

    @Override
    public CommonResultVo<List<RfModelDto>> rfModelList(RfModelDto rfModelDto) {
        try {
            // 创建查询条件的QueryWrapper
            QueryWrapper<RfModel> queryWrapper = new QueryWrapper<>();
            // 根据传入的RF模型DTO设置查询条件
            if (rfModelDto.getId() != null) {
                queryWrapper.eq("id", rfModelDto.getId());
            }
            if (rfModelDto.getDeviceTypeId() != null) {
                queryWrapper.eq("device_type_id", rfModelDto.getDeviceTypeId());
            }
            if (rfModelDto.getBrandId() != null) {
                queryWrapper.eq("brand_id", rfModelDto.getBrandId());
            }
            if (rfModelDto.getBrandName() != null) {
                queryWrapper.eq("brand_name", rfModelDto.getBrandName());
            }
            if (rfModelDto.getModelName() != null) {
                queryWrapper.eq("model_name", rfModelDto.getModelName());
            }
            if (rfModelDto.getHeadData() != null) {
                queryWrapper.eq("head_data", rfModelDto.getHeadData());
            }
            if (rfModelDto.getCodeType() != null) {
                queryWrapper.eq("code_type", rfModelDto.getCodeType());
            }
            if (rfModelDto.getStartZeroTime() != null) {
                queryWrapper.eq("start_zero_time", rfModelDto.getStartZeroTime());
            }
            if (rfModelDto.getUnitTime() != null) {
                queryWrapper.eq("unit_time", rfModelDto.getUnitTime());
            }
            if (rfModelDto.getSentCount() != null) {
                queryWrapper.eq("sent_count", rfModelDto.getSentCount());
            }
            if (rfModelDto.getAppId() != null) {
                queryWrapper.eq("app_id", rfModelDto.getAppId());
            }
            // 查询RF模型信息列表
            List<RfModel> rfModelList = modelService.list(queryWrapper);
            // 转换成RF模型DTO列表
            List<RfModelDto> rfModelDtoList = new ArrayList<>();
            for (RfModel rfModel : rfModelList) {
                RfModelDto modelDto = new RfModelDto();
                // 使用BeanUtils进行属性拷贝
                BeanUtils.copyProperties(rfModel, modelDto);
                rfModelDtoList.add(modelDto);
            }
            return CommonResultVo.SUCCESS(rfModelDtoList);
        } catch (Exception e) {
            e.printStackTrace();
            return CommonResultVo.FAILURE_MSG("Failed to fetch RF model list: " + e.getMessage());
        }

    }

    @Override
    public CommonResultVo<RfModelDto> rfModelInfo(RfModelDto rfModelDto) {
        try {
            // 构建查询条件
            QueryWrapper<RfModel> queryWrapper = new QueryWrapper<>();
            if (rfModelDto.getId() != null) {
                queryWrapper.eq("id", rfModelDto.getId());
            }
            if (rfModelDto.getDeviceTypeId() != null) {
                queryWrapper.eq("device_type_id", rfModelDto.getDeviceTypeId());
            }
            if (rfModelDto.getBrandId() != null) {
                queryWrapper.eq("brand_id", rfModelDto.getBrandId());
            }
            if (rfModelDto.getBrandName() != null) {
                queryWrapper.eq("brand_name", rfModelDto.getBrandName());
            }
            if (rfModelDto.getModelName() != null) {
                queryWrapper.eq("model_name", rfModelDto.getModelName());
            }
            if (rfModelDto.getHeadData() != null) {
                queryWrapper.eq("head_data", rfModelDto.getHeadData());
            }
            if (rfModelDto.getCodeType() != null) {
                queryWrapper.eq("code_type", rfModelDto.getCodeType());
            }
            if (rfModelDto.getStartZeroTime() != null) {
                queryWrapper.eq("start_zero_time", rfModelDto.getStartZeroTime());
            }
            if (rfModelDto.getUnitTime() != null) {
                queryWrapper.eq("unit_time", rfModelDto.getUnitTime());
            }
            if (rfModelDto.getSentCount() != null) {
                queryWrapper.eq("sent_count", rfModelDto.getSentCount());
            }
            /*if (rfModelDto.getAppId() != null) {
                queryWrapper.eq("app_id", rfModelDto.getAppId());
            }*/
            RfModel rfModel = modelService.getOne(queryWrapper);
            if (rfModel != null) {
                RfModelDto resultDto = new RfModelDto();
                // 将查询到的RF模型转换为DTO对象
                BeanUtils.copyProperties(rfModel, resultDto);
                return CommonResultVo.SUCCESS(resultDto);
            } else {
                log.warn("RF模型信息不存在，查询条件: {}", rfModelDto);
                return CommonResultVo.FAILURE_MSG("RF模型信息不存在");
            }
        } catch (Exception e) {
            log.error("获取RF模型信息发生异常", e);
            return CommonResultVo.FAILURE_MSG("Failed to fetch RF model list: " + e.getMessage());
        }
    }
}



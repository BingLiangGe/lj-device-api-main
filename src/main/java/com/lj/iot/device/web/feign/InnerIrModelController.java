package com.lj.iot.device.web.feign;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.lj.iot.common.base.vo.CommonResultVo;
import com.lj.iot.device.entity.IrModel;
import com.lj.iot.device.service.IrModelService;
import com.lj.iot.feign.device.IrModelApiFeignClient;
import com.lj.iot.feign.device.dto.IrModelDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
public class InnerIrModelController implements IrModelApiFeignClient {

    @Autowired
    private IrModelService irModelService;

    public CommonResultVo<List<IrModelDto>> irModelList(String appId, IrModelDto irModelDto) {
        try {
            log.info("开始查询IR模型列表，查询条件：{}", irModelDto);
            QueryWrapper<IrModel> queryWrapper = new QueryWrapper<>();
            if (irModelDto != null) {
                if (irModelDto.getId() != null) {
                    queryWrapper.eq("id", irModelDto.getId());
                }
                if (irModelDto.getDeviceTypeId() != null) {
                    queryWrapper.eq("device_type_id", irModelDto.getDeviceTypeId());
                }
                if (irModelDto.getBrandId() != null) {
                    queryWrapper.eq("brand_id", irModelDto.getBrandId());
                }
                if (irModelDto.getBrandName() != null) {
                    queryWrapper.eq("brand_name", irModelDto.getBrandName());
                }
                if (irModelDto.getModeName() != null) {
                    queryWrapper.eq("mode_name", irModelDto.getModeName());
                }
                if (irModelDto.getFileId() != null) {
                    queryWrapper.eq("file_id", irModelDto.getFileId());
                }
                if (irModelDto.getFileType() != null) {
                    queryWrapper.eq("file_type", irModelDto.getFileType());
                }
//                if (irModelDto.getAppId() != null) {
//                    queryWrapper.eq("app_id", irModelDto.getAppId());
//                }
            }
            List<IrModel> modelList = irModelService.list(queryWrapper);
            List<IrModelDto> modelDtoList = new ArrayList<>();
            for (IrModel model : modelList) {
                IrModelDto modelDto = new IrModelDto();
                BeanUtils.copyProperties(model, modelDto);
                modelDtoList.add(modelDto);
            }
            log.info("查询IR模型列表成功，共获取 {} 条数据", modelList.size());
            return CommonResultVo.SUCCESS(modelDtoList);
        } catch (Exception e) {
            log.error("查询IR模型列表失败：{}", e.getMessage());
            return CommonResultVo.FAILURE_MSG("获取IR模型列表失败：" + e.getMessage());
        }
    }


    public CommonResultVo<IrModelDto> irModelInfo(IrModelDto irModelDto) {
        try {
            // 构建查询条件
            QueryWrapper<IrModel> queryWrapper = new QueryWrapper<>();
            if (irModelDto.getId() != null) {
                queryWrapper.eq("id", irModelDto.getId());
            }
            if (irModelDto.getDeviceTypeId() != null) {
                queryWrapper.eq("device_type_id", irModelDto.getDeviceTypeId());
            }
            if (irModelDto.getBrandId() != null) {
                queryWrapper.eq("brand_id", irModelDto.getBrandId());
            }
            if (irModelDto.getBrandName() != null) {
                queryWrapper.eq("brand_name", irModelDto.getBrandName());
            }
            if (irModelDto.getModeName() != null) {
                queryWrapper.eq("mode_name", irModelDto.getModeName());
            }
            if (irModelDto.getFileId() != null) {
                queryWrapper.eq("file_id", irModelDto.getFileId());
            }
            if (irModelDto.getFileType() != null) {
                queryWrapper.eq("file_type", irModelDto.getFileType());
            }
//            if (irModelDto.getAppId() != null) {
//                queryWrapper.eq("app_id", irModelDto.getAppId());
//            }

            IrModel irModel = irModelService.getOne(queryWrapper);

            if (irModel != null) {
                IrModelDto resultDto = new IrModelDto();
                // 将查询到的IR模型转换为DTO对象
                BeanUtils.copyProperties(irModel, resultDto);
                return CommonResultVo.SUCCESS(resultDto);
            } else {
                log.warn("IR模型信息不存在，查询条件: {}", irModelDto);
                return CommonResultVo.FAILURE_MSG("IR模型信息不存在");
            }
        } catch (Exception e) {
            log.error("获取IR模型信息发生异常", e);
            return CommonResultVo.FAILURE_MSG("Failed to fetch IR model list: " + e.getMessage());
        }
    }

    @Override
    public CommonResultVo<List<IrModelDto>> iRModelDjiAirContr() {
        try {
            // 调用 service 层方法获取 DJI 空调对应的红外模型信息
            List<IrModel> irModelList = irModelService.getDjAirContr();
            // 将 IrModel 转换为 IrModelDto
            List<IrModelDto> modelDtoList = new ArrayList<>();
            for (IrModel irModel : irModelList) {
                IrModelDto modelDto = new IrModelDto();
                // 使用 BeanUtils 进行属性拷贝
                BeanUtils.copyProperties(irModel, modelDto);
                modelDtoList.add(modelDto);
            }
            // 记录成功查询日志，输出查询到的数据条数
            log.info("查询IR模型列表成功，共获取 {} 条数据", modelDtoList.size());
            // 返回成功的通用结果对象，携带查询到的模型数据列表
            return CommonResultVo.SUCCESS(modelDtoList);
        } catch (Exception e) {
            // 记录查询失败日志，输出失败信息
            log.error("查询IR模型列表失败：{}", e.getMessage());
            // 返回失败的通用结果对象，携带异常信息
            return CommonResultVo.FAILURE_MSG("获取IR模型列表失败：" + e.getMessage());
        }
    }
}


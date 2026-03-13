package com.lj.iot.device.web.feign;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.lj.iot.common.base.vo.CommonResultVo;
import com.lj.iot.device.entity.IrBrandType;
import com.lj.iot.device.service.IRBrandTypeService;
import com.lj.iot.feign.device.IrBrandTypeApiFeignClient;
import com.lj.iot.feign.device.dto.IrBrandTypeDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 用于处理与品牌类型相关的内部请求的控制器。
 */
@Slf4j
@RestController
@RequiredArgsConstructor
public class InnerIRBrandTypeController implements IrBrandTypeApiFeignClient {

    /**
     * 品牌类型服务的注入
     */
    @Autowired
    private IRBrandTypeService irBrandTypeService;


    @Override
    public CommonResultVo<IrBrandTypeDto> irBrandTypeInfo(IrBrandTypeDto irBrandTypeDto, String appId) {
        try {
            log.info("开始获取IR品牌类型信息，查询条件：{}，应用程序ID：{}", irBrandTypeDto, appId);

            QueryWrapper<IrBrandType> queryWrapper = new QueryWrapper<>();
            if (irBrandTypeDto != null) {
                if (irBrandTypeDto.getId() != null) {
                    queryWrapper.eq("id", irBrandTypeDto.getId());
                }
                if (irBrandTypeDto.getDeviceTypeId() != null) {
                    queryWrapper.eq("device_type_id", irBrandTypeDto.getDeviceTypeId());
                }
                if (irBrandTypeDto.getBrandId() != null) {
                    queryWrapper.eq("brand_id", irBrandTypeDto.getBrandId());
                }
                if (irBrandTypeDto.getBrandName() != null) {
                    queryWrapper.eq("brand_name", irBrandTypeDto.getBrandName());
                }
                if (irBrandTypeDto.getFirstLetter() != null) {
                    queryWrapper.eq("first_letter", irBrandTypeDto.getFirstLetter());
                }
            }
//            queryWrapper.eq("app_id", appId);

            IrBrandType brandType = irBrandTypeService.getOne(queryWrapper);

            if (brandType != null) {
                IrBrandTypeDto brandTypeDto = new IrBrandTypeDto();
                BeanUtils.copyProperties(brandType, brandTypeDto);

                log.info("成功获取IR品牌类型信息");

                return CommonResultVo.SUCCESS(brandTypeDto);
            } else {
                log.error("未找到对应的IR品牌类型信息");
                return CommonResultVo.FAILURE_MSG("未找到对应的IR品牌类型信息");
            }
        } catch (Exception e) {
            e.printStackTrace();
            log.error("获取IR品牌类型信息失败：{}", e.getMessage());
            return CommonResultVo.FAILURE_MSG("获取IR品牌类型信息失败：" + e.getMessage());
        }
    }


    @Override
    public CommonResultVo<List<IrBrandTypeDto>> irBrandTypeList(Long deviceTypeId, String appId) {
        // 参数校验
        if (deviceTypeId == null || deviceTypeId <= 0 || appId == null || appId.isEmpty()) {
            log.error("参数不合法：deviceTypeId={}, appId={}", deviceTypeId, appId);
            return CommonResultVo.FAILURE_MSG("参数不合法");
        }
        log.info("开始获取品牌类型信息，deviceTypeId: {}, appId: {}", deviceTypeId, appId);
        try {
            // 调用服务层方法，根据设备类型ID和应用程序ID获取品牌类型列表
            List<IrBrandType> irBrandTypes = irBrandTypeService.listByDeviceTypeId(deviceTypeId, appId);
            // 将实体对象列表转换为DTO对象列表
            List<IrBrandTypeDto> irBrandTypeDtos = irBrandTypes.stream()
                    .map(this::convertToDto)
                    .collect(Collectors.toList());
            // 返回包含DTO对象列表的通用结果对象
            return CommonResultVo.SUCCESS(irBrandTypeDtos);
        } catch (Exception e) {
            log.error("获取品牌类型信息时出现异常: {}", e.getMessage(), e);
            return CommonResultVo.FAILURE_MSG("获取品牌类型信息时出现异常");
        }
    }

    /**
     * 将实体对象转换为DTO对象。
     *
     * @param irBrandType 实体对象
     * @return 对应的DTO对象
     */
    private IrBrandTypeDto convertToDto(IrBrandType irBrandType) {
        IrBrandTypeDto irBrandTypeDto = new IrBrandTypeDto();
        irBrandTypeDto.setId(irBrandType.getId());
        irBrandTypeDto.setDeviceTypeId(irBrandType.getDeviceTypeId());
        irBrandTypeDto.setBrandId(irBrandType.getBrandId());
        irBrandTypeDto.setBrandName(irBrandType.getBrandName());
        irBrandTypeDto.setFirstLetter(irBrandType.getFirstLetter());
//        irBrandTypeDto.setAppId(irBrandType.getAppId());
        // 设置其他属性
        return irBrandTypeDto;
    }
}



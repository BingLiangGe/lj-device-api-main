package com.lj.iot.device.web.feign;

import com.lj.iot.common.base.vo.CommonResultVo;
import com.lj.iot.device.entity.RfBrand;
import com.lj.iot.device.service.IRfBrandService;
import com.lj.iot.feign.device.BrandApiFeignClient;
import com.lj.iot.feign.device.dto.BrandDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

/**
 * 品牌控制器
 * @author  tyj
 * @date    2024-4-8 13:41:10
 */
@Slf4j
@RestController
@RequiredArgsConstructor
public class InnerBrandController implements BrandApiFeignClient {

    @Autowired
    private IRfBrandService rfBrandService;

    @Override
    public CommonResultVo<BrandDto> brandInfo(Long brandId) {
        RfBrand brand = rfBrandService.getById(brandId);
        BrandDto dto=BrandDto.builder().build();
        BeanUtils.copyProperties(brand, dto);
        return CommonResultVo.SUCCESS(dto);
    }
}

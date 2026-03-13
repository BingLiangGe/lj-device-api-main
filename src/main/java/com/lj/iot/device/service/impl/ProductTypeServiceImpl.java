package com.lj.iot.device.service.impl;

import com.lj.iot.device.entity.ProductType;
import com.lj.iot.device.mapper.ProductTypeMapper;
import com.lj.iot.device.service.ProductTypeService;
import org.springframework.stereotype.Service;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.List;

/**
 * 领捷产品类别表 服务实现类
 *
 * @author xm
 * @since 2022-07-13
 */

@Service
public class ProductTypeServiceImpl extends ServiceImpl<ProductTypeMapper, ProductType> implements ProductTypeService {

    @Override
    public List<String> subTypeList(String productTypeRay) {
        return this.baseMapper.subTypeList(productTypeRay);
    }
}

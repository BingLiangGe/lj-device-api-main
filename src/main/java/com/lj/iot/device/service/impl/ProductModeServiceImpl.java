package com.lj.iot.device.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lj.iot.device.entity.ProductMode;
import com.lj.iot.device.mapper.ProductModeMapper;
import com.lj.iot.device.service.ProductModeService;
import org.springframework.stereotype.Service;

@Service
public class ProductModeServiceImpl extends ServiceImpl<ProductModeMapper, ProductMode> implements ProductModeService {

}


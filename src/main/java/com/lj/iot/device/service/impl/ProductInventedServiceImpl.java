package com.lj.iot.device.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lj.iot.device.entity.ProductInvented;
import com.lj.iot.device.mapper.ProductInventedMapper;
import com.lj.iot.device.service.ProductInventedService;
import org.springframework.stereotype.Service;


@Service
public class ProductInventedServiceImpl extends ServiceImpl<ProductInventedMapper, ProductInvented> implements ProductInventedService {

}

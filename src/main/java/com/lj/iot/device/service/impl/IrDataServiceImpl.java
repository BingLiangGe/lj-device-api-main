package com.lj.iot.device.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lj.iot.device.entity.IrData;
import com.lj.iot.device.mapper.IrDataMapper;
import com.lj.iot.device.service.IrDataService;
import org.springframework.stereotype.Service;


@Service
public class IrDataServiceImpl extends ServiceImpl<IrDataMapper, IrData> implements IrDataService {

}

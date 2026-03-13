package com.lj.iot.device.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lj.iot.device.entity.IrModel;
import com.lj.iot.device.mapper.IrModelMapper;
import com.lj.iot.device.service.IrModelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class IrModelServiceImpl extends ServiceImpl<IrModelMapper, IrModel> implements IrModelService {
    @Autowired
    private IrModelMapper irModelMapper;

    @Override
    public List<IrModel> getDjAirContr() {
        return irModelMapper.getIrDataDjiAirContr();
    }
}

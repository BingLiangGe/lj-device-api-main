package com.lj.iot.device.service;

import
        com.baomidou.mybatisplus.extension.service.IService;
import com.lj.iot.device.entity.IrModel;

import java.util.List;


public interface IrModelService extends IService<IrModel> {


    List<IrModel> getDjAirContr();
}

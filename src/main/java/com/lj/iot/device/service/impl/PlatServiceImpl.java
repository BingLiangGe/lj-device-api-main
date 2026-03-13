package com.lj.iot.device.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lj.iot.device.entity.JDat;
import com.lj.iot.device.entity.PlatDevice;
import com.lj.iot.device.mapper.JDatMapper;
import com.lj.iot.device.mapper.PlatDeviceMapper;
import com.lj.iot.device.service.IPlatDeviceService;
import org.springframework.stereotype.Service;

@Service
public class PlatServiceImpl extends ServiceImpl<PlatDeviceMapper, PlatDevice> implements IPlatDeviceService{

}

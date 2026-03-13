package com.lj.iot.device.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lj.iot.device.entity.RfBrandType;
import com.lj.iot.device.mapper.RfBrandTypeMapper;
import com.lj.iot.device.service.IRfBrandTypeService;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 射频产品和设备类型关联表 服务实现类
 * </p>
 *
 * @author xm
 * @since 2022-08-15
 */

@Service
public class RfBrandTypeServiceImpl extends ServiceImpl<RfBrandTypeMapper, RfBrandType> implements IRfBrandTypeService {

}

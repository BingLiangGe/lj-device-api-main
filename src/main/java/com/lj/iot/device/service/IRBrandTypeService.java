package com.lj.iot.device.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lj.iot.device.dto.BrandTypeDto;
import com.lj.iot.device.entity.IrBrandType;
import com.lj.iot.device.entity.RfBrandType;
import com.lj.iot.device.vo.BrandTypeVo;

import java.util.List;

/**
 * <p>
 * 射频产品和设备类型关联表 服务类
 * </p>
 *
 * @author xm
 * @since 2022-08-15
 */
public interface IRBrandTypeService extends IService<IrBrandType> {

    List<IrBrandType> listByDeviceTypeId(Long deviceTypeId,String AppId);

}

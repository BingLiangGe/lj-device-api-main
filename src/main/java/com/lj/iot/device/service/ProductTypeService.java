package com.lj.iot.device.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.lj.iot.device.entity.ProductType;

import java.util.List;

/**
 *
 * 领捷设产品别表 服务类
 *
 *
 * @author xm
 * @since 2022-07-13
 */
public interface ProductTypeService extends IService<ProductType> {

    List<String> subTypeList(String productTypeRay);

}

package com.lj.iot.device.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.lj.iot.device.entity.ProductThingModelKey;

import java.util.List;

/**
 * <p>
 * 产品物模型属性按键定义表 服务类
 * </p>
 *
 * @author xm
 * @since 2022-09-12
 */
public interface ProductThingModelKeyService extends IService<ProductThingModelKey> {


    List<ProductThingModelKey> keyList(String productId, Long modelId);

    ProductThingModelKey getProductThingModelKey(String productId, Long modelId, String keyCode);

    ProductThingModelKey getProductThingModelKey(String productId, Long modelId, String identify, Integer step);
}

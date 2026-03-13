package com.lj.iot.device.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.lj.iot.device.entity.Product;
import com.lj.iot.feign.device.dto.ProductDto;
import com.lj.iot.feign.device.vo.ProductHomeListVo;
import com.lj.iot.feign.device.vo.ProductListItemVo;
import com.lj.iot.feign.device.vo.ProductListVo;

import java.util.List;

/**
 *
 * 领捷产品表 服务类
 *
 *
 * @author xm
 * @since 2022-07-13
 */
public interface ProductService extends IService<Product> {

    List<ProductHomeListVo> getProductCategory(String appId);

    List<Product> getProductList(String appId);

    /**
     * 获取某个平台的产品列表，含配置
     *
     * @param appId
     * @return
     */
    List<Product> getProductListWithPlatConfig(String appId);

    /**
     * 
     * @return
     */
    List<String> getProductSignType(String appId);

    /**
     * 分组获取
     * @param appId
     * @param type
     * @return
     */
    List<ProductListItemVo> getProductListItem(String appId, String type);

    /**
     *
     * @param productDto
     * @return
     */
    Product getByConditions(ProductDto productDto);
}

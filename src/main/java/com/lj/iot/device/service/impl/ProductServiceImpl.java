package com.lj.iot.device.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lj.iot.device.entity.Product;
import com.lj.iot.device.mapper.ProductMapper;
import com.lj.iot.device.service.ProductService;
import com.lj.iot.feign.device.dto.ProductDto;
import com.lj.iot.feign.device.vo.ProductHomeListVo;
import com.lj.iot.feign.device.vo.ProductListItemVo;
import com.lj.iot.feign.device.vo.ProductListVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;


/**
 * @author Administrator
 */
@Service
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product> implements ProductService {

    @Resource
    private ProductMapper productMapper;


    @Override
    public List<ProductHomeListVo> getProductCategory(String appId) {
        return productMapper.getProductCategory(appId);
    }

    @Override
    public List<Product> getProductList(String appId) {
        return productMapper.productList(appId);
    }


    /**
     * 获取某个平台的产品列表，含配置
     *
     * @param appId
     * @return
     */
    @Override
    public List<Product> getProductListWithPlatConfig(String appId) {
        return productMapper.getProductListWithPlatConfig(appId);
    }

    @Override
    public List<String> getProductSignType(String appId) {
        return productMapper.getProductSignType(appId);
    }

    @Override
    public List<ProductListItemVo> getProductListItem(String appId, String type) {
        return productMapper.getProductListItem(appId, type);
    }

    @Override
    public Product getByConditions(ProductDto productDto) {
        return productMapper.getByConditions(productDto);
    }
}

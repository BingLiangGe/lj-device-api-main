package com.lj.iot.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lj.iot.device.entity.ProductType;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 *
 * 领捷产品类别表 Mapper 接口
 * 
 *
 * @author xm
 * @since 2022-07-13
 */
public interface ProductTypeMapper extends BaseMapper<ProductType> {



    List<String> subTypeList(@Param("productTypeRay") String productTypeRay);
}

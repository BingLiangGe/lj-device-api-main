package com.lj.iot.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lj.iot.device.entity.ProductThingModelKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 产品物模型属性按键定义表 Mapper 接口
 * </p>
 *
 * @author xm
 * @since 2022-09-12
 */

@Mapper
public interface ProductThingModelKeyMapper extends BaseMapper<ProductThingModelKey> {

    List<ProductThingModelKey> customList(@Param("productId") String productId, @Param("modelId") Long modelId);


}

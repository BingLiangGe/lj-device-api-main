package com.lj.iot.device.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lj.iot.device.entity.Product;
import com.lj.iot.feign.device.dto.ProductDto;
import com.lj.iot.feign.device.vo.ProductHomeListVo;
import com.lj.iot.feign.device.vo.ProductListItemVo;
import com.lj.iot.feign.device.vo.ProductListVo;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 *
 * 领捷产品表 Mapper 接口
 *
 *
 * @author xm
 * @since 2022-07-13
 */
public interface ProductMapper extends BaseMapper<Product> {

    @Select("SELECT\n" +
            "  pc.`id` `type`,\n" +
            "  pc.`category_name` `name`,\n" +
            "  pc.`sort`\n" +
            "FROM\n" +
            "  `product_category` pc\n" +
            "LEFT JOIN product_category_config pcc ON pc.id = pcc.product_cate_id\n" +
            "LEFT JOIN system_platform sp ON pcc.platform_id=sp.id\n" +
            "WHERE sp.`platform_code` = #{appId}\n" +
            "    AND pcc.`show` = 1 \n" +
            "  ORDER BY pc.`sort`")
    List<ProductHomeListVo> getProductCategory(String appId);

    List<Product> productList(@Param("appId") String appId);

    /**
     * 获取某个平台的产品列表，含配置
     *
     * @param appId
     * @return
     */
    List<Product> getProductListWithPlatConfig(@Param("appId") String appId);

    /**
     *
     * @return
     */
    @Select("SELECT DISTINCT p.signal_type FROM product p ,product_config pc\n" +
            ",system_platform sp\n" +
            " WHERE sp.platform_code = #{appId} AND pc.platform_id = sp.id AND p.product_id = pc.product_id GROUP BY signal_type order by signal_type asc")
    List<String> getProductSignType(String appId);

    @Select("  SELECT\n" +
            "              DISTINCT p.`product_id`,\n" +
            "              p.`product_type`,\n" +
            "              p.`product_name`,\n" +
            "             p.`signal_type`,\n" +
            "              p.`images_url`,\n" +
            "              p.`relation_device_type_id`,\n" +
            "              p.sort\n" +
            "            FROM\n" +
            "              product p ,product_config pc ,system_platform sp\n" +
            "            WHERE  p.product_id = pc.product_id\n" +
            "            AND p.`product_category_id`=#{type} AND pc.`show` = 1 AND pc.platform_id = sp.id AND sp.platform_code =#{appId} ORDER BY p.sort;")
    List<ProductListItemVo> getProductListItem(String appId, String type);

    /**
     *
     * @param productDto
     * @return
     */
    Product getByConditions(@Param("productDto") ProductDto productDto);
}

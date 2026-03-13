package com.lj.iot.device.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 产品与应用关联表实体类
 * @author geliangbin
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("product_app_rel")
public class ProductAppRel implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键，自动生成
     */
    private Long id;

    /**
     * 应用ID，默认为1
     */
    private String appId;

    /**
     * 产品Id
     */
    private String productId;
}

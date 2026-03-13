package com.lj.iot.device.entity;

import lombok.Data;

import java.util.Date;

@Data
public class ProductConfig {
    // 主键
    private Integer id;

    // 平台id
    private Integer platformId;

    // 产品分类id
    private String productId;

    // 创建时间
    private Date createTime;

    // 展示开关，0-关，1-开
    private Integer show;
}

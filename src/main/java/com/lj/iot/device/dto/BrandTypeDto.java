package com.lj.iot.device.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BrandTypeDto implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    private Long id;

    /**
     * 设备类型
     */
    private Long deviceTypeId;

    /**
     * 产品名称
     */
    private String brandName;

    /**
     * 首字母
     */
    private String firstLetter;


    /**
     * 应用ID
     */
    private String appId;
}

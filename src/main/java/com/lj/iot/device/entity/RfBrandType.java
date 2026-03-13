package com.lj.iot.device.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * <p>
 * 
 * </p>
 *
 * @author xm
 * @since 2022-09-23
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("rf_brand_type")
public class RfBrandType implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 应用ID，默认为1
     */
    @TableField(exist = false)
    private String appId;

    /**
     * 设备类型ID
     */
    private Long deviceTypeId;

    /**
     * 产品ID
     */
    private Long brandId;

    /**
     * 产品名称
     */
    private String brandName;

    /**
     * 首字母
     */
    private String firstLetter;
}

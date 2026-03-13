package com.lj.iot.device.entity;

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
 * @since 2022-09-20
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("ir_data")
public class IrData implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    /**
     * 应用ID，默认为1
     */
    private String appId;

    /**
     * 文件编号
     */
    private String fileId;

    /**
     * 索引
     */
    private String dataIndex;

    /**
     * 红外码
     */
    private String irData;
}

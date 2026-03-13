package com.lj.iot.device.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * 应用回调URL关联实体类
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("app_callback_url_rel")
public class AppCallbackUrlRel implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * ID，自增长
     */
    private Long id;

    /**
     * 业务线标识ID
     */
    private String appId;

    /**
     * 消息回调地址
     */
    private String callbackUrl;

    /**
     * 创建时间，默认为当前时间
     */
    private Date createTime;

    /**
     * 更新时间，默认为当前时间
     */
    private Date updateTime;
}

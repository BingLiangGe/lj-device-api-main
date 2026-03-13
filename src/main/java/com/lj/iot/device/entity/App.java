package com.lj.iot.device.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("app")
public class App implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 应用名称：1:岭捷酒店，2：岭捷娱乐，3:岭捷智能
     */
    private String id;

    /**
     * 应用名称
     */
    private String name;

    /**
     * 应用图片url
     */
    private String icon;

    /**
     * android: 包名/ios: bundleId
     */
    private String packageName;

    /**
     * 创建者
     */
    private String createUser;

    /**
     * 更新者
     */
    private String updateUser;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 是否属于第三方平台 0:不是,1:是
     */
    private boolean thirdPlat;
}

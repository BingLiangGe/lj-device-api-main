package com.lj.iot.device.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.FastjsonTypeHandler;
import com.lj.iot.common.base.dto.ThingModel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

/**
 * 设备平台表
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("plat_device")
public class PlatDevice implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Integer id;

    /**
     * 设备ID
     */
    private String deviceId;

    /**
     * 领捷产品Id
     */
    private String productId;

    /**
     * 产品类型（可能是子类型的）
     */
    private String productType;

    /**
     * 产品类型（跟随product表）
     */
    private String realProductType;

    /**
     * 顶级产品类型
     */
    private String topProductType;

    /**
     * 用户自定义名称
     */
    private String deviceName;

    /**
     * 用户自定义辅助名称
     */
    private String customName;

    /**
     * 分组ID
     */
    private String groupId;

    /**
     * 设备品牌id
     */
    private Long brandId;

    /**
     * 设备品牌名称
     */
    private String brandName;

    /**
     * 主控设备Id
     */
    private String masterDeviceId;

    /**
     * 主控产品ID
     */
    private String masterProductId;

    /**
     * 设备型号id
     */
    private Long modelId;

    /**
     * 设备型号名称
     */
    private String modelName;

    /**
     * 信号类型;IR:红外;RF:射频;Mesh:Mesh设备;Master:主控设备
     */
    private String signalType;

    /**
     * 设备物模型对应的值存储
     */
    @TableField(typeHandler = FastjsonTypeHandler.class, javaType = true)
    private ThingModel thingModel;

    /**
     * 属性修改时间
     */
    private Date handlerTime;

    /**
     * 设备状态：在线1,离线0,删除2
     */
    private Integer status;

    /**
     * 设备状态更新时间
     */
    private Date statusTime;

    /**
     * 父Id
     */
    private String parentId;

    /**
     * 物理设备Id
     */
    private String physicalDeviceId;

    /**
     * 前端列表是否显示（有虚设备的地方主设备不显示）
     */
    private Integer isShow;

    /**
     * 图片
     */
    private String imagesUrl;

    /**
     * 创建时间，默认为当前时间
     */
    private Date createTime;

    /**
     * 更新时间，默认为当前时间
     */
    private Date updateTime;

    /**
     * 控制器设备Id
     */
    private String controlDeviceId;

    /**
     * 控制器产品ID
     */
    private String controlProductId;

    /**
     * 是否在场景中显示
     */
    private Integer isShowScene;

    /**
     * 是否删除 0未删除 1删除
     */
    private Integer isDel;

    /**
     * 硬件版本号
     */
    private String hardWareVersion;

    /**
     * 软件版本号
     */
    private String softWareVersion;

    /**
     * 蓝牙版本号
     */
    private String bluetoothVersion;

    /**
     * 智能门锁密码
     */
    private String doorPwd;

    /**
     * 彩灯-颜色值
     */
    private Integer saturation;

    /**
     * 彩灯-颜色值2
     */
    private Integer hue;

    /**
     * WiFi名称
     */
    private String wifiName;

    /**
     * WiFi密码
     */
    private String wifiPwd;

    /**
     * 回复时间
     */
    private Date messageTime;

    /**
     * wifi信号值
     */
    private Integer wifiSs;

    /**
     * wifi信号等级
     */
    private Integer wifiLevel;

    /**
     * 下线时间
     */
    private Date downTime;

    /**
     * 应用key
     */
    private String appKey;

    /**
     * 网络key
     */
    private String networkKey;

    /**
     * 设备key
     */
    private String deviceKey;

    /**
     * 是否已绑定
     */
    private Integer bindStatus;

    /**
     * 绑定时间
     */
    private Date bindTime;

    /**
     * 音量
     */
    private Integer volume;

    /**
     * 纬度
     */
    private String latitude;

    /**
     * 经度
     */
    private String longitude;

    /**
     * 智能房间锁秘钥
     */
    private String lockSecret;

    /**
     * 智能房间锁授权码
     */
    private String lockAuthCode;

    /**
     * 半径
     */
    private Integer radius;

    /**
     * 设置经度
     */
    private String settingLng;

    /**
     * 设置纬度
     */
    private String settingLat;

    /**
     * 观看状态
     */
    private Integer watchStatus;

    /**
     * 872key
     */
    private String networkAppKey;

    /**
     * 应用ID，默认为1
     */
    private String appId;

    /**
     * 是否已绑定
     */
    private Integer isBound;

    /**
     * 是否属于第三方平台 0:不是,1:是
     */
    private Integer isThirdPlat;
}

package com.lj.iot.device.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SceneSendVo implements Serializable {

    private Long sceneId;

    private String sceneName;

    private List<SceneSendInfoVo> deviceList;
}

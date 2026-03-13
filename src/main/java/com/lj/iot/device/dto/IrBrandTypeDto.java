package com.lj.iot.device.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class IrBrandTypeDto {

    /**
     * 设备类型ID
     */
    @NotNull(message = "设备类型ID不能为空")
    private Long deviceTypeId;
}

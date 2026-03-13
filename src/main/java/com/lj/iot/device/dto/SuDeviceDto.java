package com.lj.iot.device.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SuDeviceDto {
    /**
     * mesh子设备ID
     */
    private String deviceId;
}

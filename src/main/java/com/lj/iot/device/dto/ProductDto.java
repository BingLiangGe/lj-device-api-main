package com.lj.iot.device.dto;

import lombok.Data;
import lombok.ToString;

import java.io.Serializable;

@Data
@ToString
public class ProductDto implements Serializable {
    private static final long serialVersionUID = 1L;

    private String productId;

    private String productName;
}

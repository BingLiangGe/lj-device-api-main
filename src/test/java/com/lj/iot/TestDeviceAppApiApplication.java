package com.lj.iot;

import com.lj.iot.common.base.enums.AppPlatEnum;
import com.lj.iot.common.base.vo.CommonResultVo;
import com.lj.iot.device.web.feign.*;
import com.lj.iot.feign.device.dto.DeviceDto;
import com.lj.iot.feign.device.dto.IrBrandTypeDto;
import com.lj.iot.feign.device.dto.IrModelDto;
import com.lj.iot.feign.device.dto.ProductThingModelKeyDto;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;

@RunWith(SpringRunner.class) // 实现Spring Boot单元测试
@SpringBootTest // 标记Spring Boot测试，并加载应用容器
public class TestDeviceAppApiApplication {
    @Resource
    private InnerDeviceController innerDeviceController;

    @Autowired
    private InnerProductController innerProductController;

    @Autowired
    private InnerIRBrandTypeController innerIRBrandTypeController;

    @Autowired
    private InnerIrModelController innerIrModelController;

    @Autowired
    private InnerAirControlWordController innerAirControlWordController;

    @Test
    public void testDeviceInfo(){
        CommonResultVo<DeviceDto> resultVo = innerDeviceController.deviceInfo(AppPlatEnum.INTELLIGENCE_APP_ID.getCode(),"15da618c9a8e");
        System.out.println(resultVo.getData());
    }

    /**
     * ------------air_control_word-----------
     */
    @Test
    public void testGetAirControlWord() {
        CommonResultVo<?> result = innerAirControlWordController.getAirControlWord("feng1 shan4 deng1 zong3 guan1");
        System.out.println("debug占用行");
    }

    /**
     * ------------产品相关-----------
     */
    @Test
    public void testProductList() {
        CommonResultVo<?> result = innerProductController.productList("intelligence");
        // 在控制台输出hello()方法的返回值
        System.out.println("debug占用行");
    }

    @Test
    public void testProductListMap() {
        CommonResultVo<?> result = innerProductController.productListMap("intelligence");
        // 在控制台输出hello()方法的返回值
        System.out.println("debug占用行");
    }

    @Test
    public void testGetProductThingModelKey() {
        ProductThingModelKeyDto dto = new ProductThingModelKeyDto();
        dto.setId(275L);
        dto.setProductId("9337718");
        dto.setModelId(0L);
        dto.setDelay(0);
        dto.setTime(1);
        dto.setKeyName("关闭风扇");
        dto.setKeyIdx(0);
        dto.setIdentifier("stopfan");
        dto.setKeyCode("stopfan");
        dto.setMode("=");
        dto.setStep(0);
        CommonResultVo<?> result = innerProductController.getProductThingModelKey(dto);
        System.out.println("debug占用行");
    }

    @Test
    public void testSaveDeviceModel() {
//        private String productId;
//        private String modeCode;
//        private String modeName;
//        private ThingModel;
//        private LocalDateTime createTime;
//        private LocalDateTime updateTime;
//        private String appId;
//        SaveDeviceModelDto dto = SaveDeviceModelDto.builder()
//                .productId().build();
//        innerProductController.saveDeviceModel(dto);
    }

    /**
     * ------------IR品牌相关-----------
     */
    @Test
    public void testIrBrandTypeInfo() {
        IrBrandTypeDto irBrandTypeDto = new IrBrandTypeDto();
        irBrandTypeDto.setId(5018L);
        irBrandTypeDto.setAppId("intelligence");
        irBrandTypeDto.setDeviceTypeId(60L);
        irBrandTypeDto.setBrandId(null);
        irBrandTypeDto.setBrandName("美的");
        irBrandTypeDto.setFirstLetter(null);
        String appId = "intelligence";
        CommonResultVo<?> result = innerIRBrandTypeController.irBrandTypeInfo(irBrandTypeDto, appId);
        System.out.println("debug占用行");
    }

    @Test
    public void testIrBrandTypeList() {
        CommonResultVo<?> result = innerIRBrandTypeController.irBrandTypeList(60L, "intelligence");
        System.out.println("debug占用行");
    }

    /**
     * ------------IR模型相关-----------
     */
    @Test
    public void testIrModelList() {
        IrModelDto irModelDto = new IrModelDto();
        irModelDto.setId(1L);
        irModelDto.setDeviceTypeId(1L);
        irModelDto.setBrandId(1L);
        irModelDto.setBrandName("hh");
        irModelDto.setModeName("aa");
        irModelDto.setFileId("12345");
        irModelDto.setFileType("qq");
        CommonResultVo<?> result = innerIrModelController.irModelList("intelligence",irModelDto);
        System.out.println("debug占用行");
    }

    @Test
    public void testIrModelInfo() {
        IrModelDto irModelDto = new IrModelDto();
        irModelDto.setId(1L);
        irModelDto.setDeviceTypeId(1L);
        irModelDto.setBrandId(1L);
        irModelDto.setBrandName("hh");
        irModelDto.setModeName("aa");
        irModelDto.setFileId("12345");
        irModelDto.setFileType("qq");
        CommonResultVo<?> result = innerIrModelController.irModelInfo(irModelDto);
        System.out.println("debug占用行");
    }

    @Test
    public void testIRModelDjiAirContr() {
        CommonResultVo<?> result = innerIrModelController.iRModelDjiAirContr();
        System.out.println("debug占用行");
    }


}

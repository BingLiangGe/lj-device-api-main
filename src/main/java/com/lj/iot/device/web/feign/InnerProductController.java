package com.lj.iot.device.web.feign;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.lj.iot.common.base.vo.CommonResultVo;
import com.lj.iot.common.sso.util.LoginUtils;
import com.lj.iot.device.entity.*;
import com.lj.iot.device.service.*;
import com.lj.iot.feign.device.ProductApiFeignClient;
import com.lj.iot.feign.device.dto.*;
import com.lj.iot.feign.device.vo.DeviceMeshKeyVo;
import com.lj.iot.feign.device.vo.ProductHomeListVo;
import com.lj.iot.feign.device.vo.ProductListVo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.compress.utils.Lists;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequiredArgsConstructor
public class InnerProductController implements ProductApiFeignClient {

    @Autowired
    private ProductService productService;

    @Autowired
    private ProductTypeService productTypeService;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Autowired
    private ProductThingModelKeyService productThingModelKeyService;

    @Autowired
    private ProductInventedService productInventedService;

    @Autowired
    private ProductModeService productModeService;

    @Autowired
    private IUserDeviceMeshKeyService userDeviceMeshKeyService;


    @Override
    public CommonResultVo<List<String>> getProductTypeSubTypeList(String productTypeRay) {
        List<String> subProductTypeList = productTypeService.subTypeList(productTypeRay);
        return CommonResultVo.SUCCESS(subProductTypeList);
    }

    @Override
    public CommonResultVo<List<ProductTypeDto>> getProductTypeList(Long parentId) {

        List<ProductType> list= productTypeService.list(new QueryWrapper<>(ProductType.builder()
                .parentId(0L)
                .signType(0)
                .build()));

        List<ProductTypeDto> respList = Lists.newArrayList();
        for (ProductType productType : list
        ) {
            ProductTypeDto dto=ProductTypeDto.builder().build();;
            BeanUtils.copyProperties(productType, dto);

            respList.add(dto);
        }

        return CommonResultVo.SUCCESS(respList);
    }

    @Override
    public CommonResultVo<List<DeviceMeshKeyVo>> deviceMeshKeyListScreen(DeviceMeshKeyVo vo) {

        List<UserDeviceMeshKey> keyList = userDeviceMeshKeyService.list(new QueryWrapper<>(UserDeviceMeshKey.builder()
                .deviceId(vo.getDeviceId())
                .identifier(vo.getIdentifier())
                .value(Integer.valueOf(vo.getValue()))
                .build()));

        List<DeviceMeshKeyVo> respList = Lists.newArrayList();
        for (UserDeviceMeshKey userDeviceMeshKey : keyList
        ) {
            respList.add(DeviceMeshKeyVo.builder()
                    .deviceId(userDeviceMeshKey.getDeviceId())
                    .productId(userDeviceMeshKey.getProductId())
                    .productKeyId(userDeviceMeshKey.getProductKeyId())
                    .id(userDeviceMeshKey.getId())
                    .identifier(userDeviceMeshKey.getIdentifier())
                    .userId(userDeviceMeshKey.getUserId())
                    .keyName(userDeviceMeshKey.getKeyName())
                    .value(userDeviceMeshKey.getValue())
                    .sceneId(userDeviceMeshKey.getSceneId()).build());
        }
        return CommonResultVo.SUCCESS(respList);
    }

    @Override
    public CommonResultVo<String> removeDeviceMeshKey(String deviceId) {
        userDeviceMeshKeyService.remove(new QueryWrapper<>(UserDeviceMeshKey.builder().deviceId(deviceId).build()));
        return CommonResultVo.SUCCESS();
    }

    @Override
    public CommonResultVo<String> editDeviceMeshKey(DeviceMeshKeyVo userDeviceMeshKey) {
        userDeviceMeshKeyService.updateById(UserDeviceMeshKey.builder()
                .deviceId(userDeviceMeshKey.getDeviceId())
                .productId(userDeviceMeshKey.getProductId())
                .productKeyId(userDeviceMeshKey.getProductKeyId())
                .id(userDeviceMeshKey.getId())
                .identifier(userDeviceMeshKey.getIdentifier())
                .userId(userDeviceMeshKey.getUserId())
                .keyName(userDeviceMeshKey.getKeyName())
                .value(userDeviceMeshKey.getValue())
                .sceneId(userDeviceMeshKey.getSceneId())
                .build());
        return CommonResultVo.SUCCESS();
    }

    @Override
    public CommonResultVo<DeviceMeshKeyVo> getDeviceMethKeyInfo(String id) {

        UserDeviceMeshKey userDeviceMeshKey = userDeviceMeshKeyService.getOne(new QueryWrapper<>(UserDeviceMeshKey.builder()
                .id(Long.valueOf(id))
                .build()));
        return CommonResultVo.SUCCESS(DeviceMeshKeyVo.builder()
                .deviceId(userDeviceMeshKey.getDeviceId())
                .productId(userDeviceMeshKey.getProductId())
                .productKeyId(userDeviceMeshKey.getProductKeyId())
                .id(userDeviceMeshKey.getId())
                .identifier(userDeviceMeshKey.getIdentifier())
                .userId(userDeviceMeshKey.getUserId())
                .keyName(userDeviceMeshKey.getKeyName())
                .value(userDeviceMeshKey.getValue())
                .sceneId(userDeviceMeshKey.getSceneId()).build());
    }

    @Override
    public CommonResultVo<List<DeviceMeshKeyVo>> deviceMethKeyList(String deviceId) {

        List<UserDeviceMeshKey> userDeviceRfKeys = userDeviceMeshKeyService.list(new QueryWrapper<>(UserDeviceMeshKey.builder()
                .deviceId(deviceId)
                .build()));

        List<DeviceMeshKeyVo> respList = Lists.newArrayList();
        for (UserDeviceMeshKey userDeviceMeshKey : userDeviceRfKeys
        ) {
            respList.add(DeviceMeshKeyVo.builder()
                    .deviceId(userDeviceMeshKey.getDeviceId())
                    .productId(userDeviceMeshKey.getProductId())
                    .productKeyId(userDeviceMeshKey.getProductKeyId())
                    .id(userDeviceMeshKey.getId())
                    .identifier(userDeviceMeshKey.getIdentifier())
                    .userId(userDeviceMeshKey.getUserId())
                    .keyName(userDeviceMeshKey.getKeyName())
                    .value(userDeviceMeshKey.getValue())
                    .sceneId(userDeviceMeshKey.getSceneId()).build());
        }
        return CommonResultVo.SUCCESS(respList);
    }

    @Override
    public CommonResultVo<ProductThingModelKeyDto> getProductThingModelKey(ProductThingModelKeyDto dto) {
        ProductThingModelKey productThingModelKey = productThingModelKeyService.getProductThingModelKey(dto.getProductId(), dto.getModelId(), dto.getKeyCode());
        return CommonResultVo.SUCCESS(ProductThingModelKeyDto.builder()
                .keyIdx(productThingModelKey.getKeyIdx())
                .time(productThingModelKey.getTime())
                .delay(productThingModelKey.getDelay())
                .build());
    }

    @Override
    public CommonResultVo<String> saveDeviceModel(SaveDeviceModelDto dto) {
        ProductMode productMode = productModeService.getOne(new LambdaQueryWrapper<ProductMode>()
                .eq(ProductMode::getProductId, dto.getProductId())
                .eq(ProductMode::getModeCode, dto.getModeCode())
        );

        if (productMode != null) {
            productMode.setThingModel(dto.getThingModel());
            productMode.setModeName(dto.getModeName());
            productModeService.updateById(productMode);
        } else {
            productModeService.save(ProductMode.builder()
                    .productId(dto.getProductId())
                    .thingModel(dto.getThingModel())
                    .modeCode(dto.getModeCode())
                    .modeName(dto.getModeName()).build());
        }
        return CommonResultVo.SUCCESS();
    }

    @Override
    public CommonResultVo<String> saveDeviceMeshKey(SaveDeviceMethKeyDto dto) {
        userDeviceMeshKeyService.save(UserDeviceMeshKey.builder()
                .productKeyId(dto.getProductKeyId())
                .keyName(dto.getKeyName())
                .deviceId(dto.getDeviceId())
                .value(dto.getValue())
                .sceneId(dto.getSceneId())
                .identifier(dto.getIdentifier())
                .userId(dto.getUserId())
                .productId(dto.getProductId())
                .build());
        return CommonResultVo.SUCCESS();
    }


    /**
     * 根据平台code获取平台产品列表
     *
     * @param appId
     * @return
     */
    public CommonResultVo<List<ProductDto>> productList(String appId) {
        List<ProductDto> productDtos = new ArrayList<>();
        try {
            // 记录开始获取产品列表的日志
            log.info("开始获取产品列表，appId: {}", appId);
            List<Product> productList = productService.getProductListWithPlatConfig(appId);
            log.info("获取产品列表成功，产品数量: {}", productList.size()); // 打印产品数量
            // 打印产品列表
            log.debug("产品列表: {}", productList);
            // 遍历产品列表，进行属性拷贝
            for (Product product : productList) {
                ProductDto productDto = new ProductDto();
                // 将 Product 中的属性复制到 ProductDto 中
                BeanUtils.copyProperties(product, productDto);
                List<ProductConfig> configs = product.getConfigs();
                if (CollUtil.isNotEmpty(configs)) {
                    List<ProductConfigDto> productConfigDtos = new ArrayList<>();
                    for (ProductConfig productConfig : configs) {
                        ProductConfigDto productConfigDto = new ProductConfigDto();
                        BeanUtils.copyProperties(productConfig, productConfigDto);
                        productConfigDtos.add(productConfigDto);
                    }
                    productDto.setConfigs(productConfigDtos);
                }

                productDtos.add(productDto);
            }
            return CommonResultVo.SUCCESS(productDtos);
        } catch (Exception e) {
            // 记录获取产品列表失败的日志，并记录异常信息
            log.error("获取产品列表失败，异常信息: {}", e.getMessage(), e);
            return CommonResultVo.FAILURE_MSG("获取产品列表失败");
        }
    }

    @Override
    public CommonResultVo<List<ProductListVo>> productListVo(String appId) {

        List<ProductHomeListVo> productListVoList = productService.getProductCategory(appId);

        List<ProductListVo> respList = Lists.newArrayList();
        for (ProductHomeListVo listVo : productListVoList) {


            respList.add(ProductListVo.builder()
                    .type(listVo.getType())
                    .name(listVo.getName())
                    .data(productService.getProductListItem(appId, listVo.getType())).build());
        }
        return CommonResultVo.SUCCESS(respList);
    }

    public CommonResultVo<Map<String, List<ProductDto>>> productListMap(String appId) {

        Map<String, List<ProductDto>> productMap = new HashMap<>();
        try {
            // 记录开始获取产品列表的日志
            log.info("开始获取产品列表，appId: {}", appId);
            List<Product> productList = productService.getProductListWithPlatConfig(appId);
            // 遍历产品列表，按类别分类
            for (Product product : productList) {
                String category = product.getProductType(); // 以产品的类别作为 Map 的 key
                if (!productMap.containsKey(category)) {
                    productMap.put(category, new ArrayList<>());
                }
                ProductDto productDto = new ProductDto();
                BeanUtils.copyProperties(product, productDto);

                List<ProductConfig> configs = product.getConfigs();
                if (CollUtil.isNotEmpty(configs)) {
                    List<ProductConfigDto> productConfigDtos = new ArrayList<>();
                    for (ProductConfig productConfig : configs) {
                        ProductConfigDto productConfigDto = new ProductConfigDto();
                        BeanUtils.copyProperties(productConfig, productConfigDto);
                        productConfigDtos.add(productConfigDto);
                    }
                    productDto.setConfigs(productConfigDtos);
                }

                productMap.get(category).add(productDto);
            }
            return CommonResultVo.SUCCESS(productMap);
        } catch (Exception e) {
            log.error("获取产品列表失败，异常信息: {}", e.getMessage(), e);
            return CommonResultVo.FAILURE_MSG("获取产品列表失败");
        }
    }


    public CommonResultVo<ProductDto> productInfo(ProductDto productDto) {
        // 初始化通用结果对象
        CommonResultVo<ProductDto> resultVo = new CommonResultVo<>();
        try {
            // 查询数据库获取产品信息
            QueryWrapper<Product> queryWrapper = new QueryWrapper<>();
            if (productDto.getProductId() != null) {
                queryWrapper.eq("product_id", productDto.getProductId());
            }
            if (productDto.getProductName() != null) {
                queryWrapper.eq("product_name", productDto.getProductName());
            }
            if (productDto.getProductType() != null) {
                queryWrapper.eq("product_type", productDto.getProductType());
            }
            if (productDto.getControlProductId() != null) {
                queryWrapper.eq("control_product_id", productDto.getControlProductId());
            }
            if (productDto.getSignalType() != null) {
                queryWrapper.eq("signal_type", productDto.getSignalType());
            }
            if (productDto.getRelationDeviceTypeId() != null) {
                queryWrapper.eq("relation_device_type_id", productDto.getRelationDeviceTypeId());
            }
            if (productDto.getImagesUrl() != null) {
                queryWrapper.eq("images_url", productDto.getImagesUrl());
            }
            if (productDto.getIsShowScene() != null) {
                queryWrapper.eq("is_show_scene", productDto.getIsShowScene());
            }
            if (productDto.getProductCode() != null) {
                queryWrapper.eq("product_code", productDto.getProductCode());
            }
            if (productDto.getIsAddKey() != null) {
                queryWrapper.eq("is_add_key", productDto.getIsAddKey());
            }
            if (productDto.getAppId() != null) {
                queryWrapper.eq("app_id", productDto.getAppId());
            }
            // 查询数据库获取产品信息
            Product productInfo = productService.getOne(queryWrapper);
            // 将 Product 转换为 ProductDto
            ProductDto productDtoInfo = new ProductDto();
            BeanUtils.copyProperties(productInfo, productDtoInfo);
            productDtoInfo.setThingModels(JSON.toJSONString(productInfo.getThingModel()));
            productDtoInfo.setThingModel(productInfo.getThingModel());
            // 封装产品详情到通用结果对象中，并返回成功结果
            return CommonResultVo.SUCCESS(productDtoInfo);
        } catch (Exception e) {
            e.printStackTrace();
            // 返回失败消息
            return CommonResultVo.FAILURE_MSG("获取产品详情失败");
        }
    }

    @Override
    public CommonResultVo<ProductTypeDto> getCacheProductType(String productType) {
        try {
            ProductTypeDto productTypeDto;
            // 从缓存中获取产品类型信息
            productTypeDto = (ProductTypeDto) redisTemplate.opsForValue().get(productType);
            if (productTypeDto != null) {
                // 如果缓存中存在，则直接返回缓存中的数据
                log.info("Retrieved product type '{}' from cache", productType);
                return CommonResultVo.SUCCESS(productTypeDto);
            }

            // 如果缓存中不存在，则从数据库中查询
            QueryWrapper<ProductType> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().eq(ProductType::getProductType, productType);
            ProductType productTypeEntity = productTypeService.getOne(queryWrapper);

            if (productTypeEntity != null) {
                // 将数据库中查询到的数据转换为 DTO 对象
                productTypeDto = new ProductTypeDto();
                BeanUtils.copyProperties(productTypeEntity, productTypeDto);
                // 将查询到的数据存入缓存中，设置过期时间为 1 小时
                redisTemplate.opsForValue().set(productType, productTypeDto, 1, TimeUnit.HOURS);
                log.info("Retrieved product type '{}' from database", productType);
                return CommonResultVo.SUCCESS(productTypeDto);
            } else {
                // 如果数据库中未找到数据，则返回失败消息
                return CommonResultVo.FAILURE_MSG("Product type not found");
            }
        } catch (Exception e) {
            // 返回失败消息，出现异常
            return CommonResultVo.FAILURE_MSG("Error: " + e.getMessage());
        }
    }

    /**
     * 根据产品类型代码获取顶级产品类型信息
     *
     * @param productType 产品类型代码
     * @return 包含产品类型信息的通用结果对象
     */
    public CommonResultVo<ProductTypeDto> getTopProductType(String productType) {
        try {
            log.info("开始查询数据库，获取产品类型信息，产品类型：{}", productType);

            // 查询数据库获取产品类型
            ProductType productTypeEntity = getProductTypeEntity(productType);

            if (productTypeEntity != null) {
                // 将数据库查询结果转换为 DTO 对象
                ProductTypeDto productTypeDto = new ProductTypeDto();
                BeanUtils.copyProperties(productTypeEntity, productTypeDto);
                // 返回成功结果，携带产品类型信息
                log.info("成功获取产品类型信息：{}", productType);
                return CommonResultVo.SUCCESS(productTypeDto);
            } else {
                // 如果数据库中未找到相应产品类型，则返回失败消息
                log.warn("未找到产品类型：{}", productType);
                return CommonResultVo.FAILURE_MSG("未找到产品类型");
            }
        } catch (Exception e) {
            // 返回失败消息，包含异常信息
            log.error("获取产品类型信息时发生错误：{}", e.getMessage(), e);
            return CommonResultVo.FAILURE_MSG("错误: " + e.getMessage());
        }
    }

    /**
     * 根据产品类型代码获取对应的产品类型实体对象
     *
     * @param productTypeCode 产品类型代码
     * @return 产品类型实体对象，如果不存在则返回 null
     */
    private ProductType getProductTypeEntity(String productTypeCode) {
        // 根据产品类型代码从数据库中查询产品类型
        ProductType productType = productTypeService.getOne(new LambdaQueryWrapper<ProductType>()
                .eq(ProductType::getProductType, productTypeCode)
                .last(" limit 1")
        );
        // 如果产品类型存在且不是顶级类型，则继续查询其父级类型
        if (productType != null && productType.getParentId() != 0) {
            String[] productTypeRay = productType.getProductTypeRay().split("\\|");
            if (productTypeRay.length > 1) {
                productType = productTypeService.getById(Long.valueOf(productTypeRay[1]));
            }
        }
        return productType;
    }


    /**
     * 获取产品类型信息
     *
     * @param productTypeDto 包含产品类型查询条件的DTO对象
     * @return 包含产品类型信息列表的通用结果对象
     */

    public CommonResultVo<List<ProductTypeDto>> productTypes(ProductTypeDto productTypeDto) {
        try {
            if (productTypeDto == null) {
                return CommonResultVo.FAILURE_MSG("产品类型查询条件不能为空");
            }
            QueryWrapper<ProductType> queryWrapper = new QueryWrapper<>();

            if (productTypeDto.getId() != null) {
                queryWrapper.eq("id", productTypeDto.getId());
            }
            if (productTypeDto.getParentId() != null) {
                queryWrapper.eq("parent_id", productTypeDto.getParentId());
            }
            if (productTypeDto.getProductTypeRay() != null) {
                queryWrapper.eq("product_type_ray", productTypeDto.getProductTypeRay());
            }
            if (productTypeDto.getProductType() != null) {
                queryWrapper.eq("product_type", productTypeDto.getProductType());
            }
            if (productTypeDto.getProductTypeName() != null) {
                queryWrapper.eq("product_type_name", productTypeDto.getProductTypeName());
            }
            if (productTypeDto.getImagesUrl() != null) {
                queryWrapper.eq("images_url", productTypeDto.getImagesUrl());
            }
            if (productTypeDto.getAppId() != null) {
                queryWrapper.eq("app_id", productTypeDto.getAppId());
            }
            // 打印日志：输出查询条件
            log.info("Product type query parameters: {}", productTypeDto);
            // 查询数据库获取产品类型信息列表
            List<ProductType> productTypeList = productTypeService.list(queryWrapper);

            // 如果查询结果不为空，则进行值转换，否则直接返回空列表
            if (productTypeList != null && !productTypeList.isEmpty()) {
                // 转换查询结果中的值
                List<ProductTypeDto> resultList = new ArrayList<>();
                for (ProductType type : productTypeList) {
                    ProductTypeDto dto = new ProductTypeDto();
                    // 将查询结果中的每个字段值复制到新的DTO对象中
                    BeanUtils.copyProperties(type, dto);
                    resultList.add(dto);
                }
                // 打印日志：输出查询结果
                log.info("Product type query result: {}", resultList);
                // 封装产品类型列表到通用结果对象中，并返回成功结果
                return CommonResultVo.SUCCESS(resultList);
            } else {
                // 返回空列表
                return CommonResultVo.SUCCESS(new ArrayList<>());
            }
        } catch (Exception e) {
            // 打印错误日志
            log.error("Error occurred while getting product type information", e);
            // 返回失败消息
            return CommonResultVo.FAILURE_MSG("获取产品类型信息失败");
        }
    }

    public CommonResultVo<List<String>> subTypeList(String productTypeRay) {
        try {
            // 记录日志：开始获取子类型列表
            log.info("开始获取子类型列表，产品类型雷达：{}", productTypeRay);
            // 调用业务层方法获取子类型列表
            List<String> subTypeList = productTypeService.subTypeList(productTypeRay);
            // 封装成功结果并返回
            return CommonResultVo.SUCCESS(subTypeList);
        } catch (Exception e) {
            // 封装失败消息并返回
            return CommonResultVo.FAILURE_MSG("获取子类型列表失败: " + e.getMessage());
        }
    }

    public CommonResultVo<Map<String, String>> productTypeMap() {
        try {
            // 获取产品类型列表
            List<ProductType> productTypeList = productTypeService.list(new QueryWrapper<>(ProductType.builder()
                    .signType(0).build()));

            // 将产品类型列表转换为 Map
            Map<String, String> productTypeMap = productTypeList.stream()
                    .collect(Collectors.toMap(ProductType::getProductType, ProductType::getImagesUrl));
            // 返回包含产品类型 Map 的通用结果对象
            return CommonResultVo.SUCCESS(productTypeMap);
        } catch (Exception e) {
            e.printStackTrace();
            // 返回失败消息
            return CommonResultVo.FAILURE_MSG("获取产品类型 Map 失败: " + e.getMessage());
        }
    }

    public CommonResultVo<ProductThingModelKeyDto> productThingModelKeyInfo(ProductThingModelKeyDto productThingModelKeyDto) {
        try {
            // 根据传入的参数个数和类型调用不同的方法
            if (productThingModelKeyDto.getStep() != null) {
                // 获取指定产品、模型、标识和值的物模型属性按键
                ProductThingModelKey productThingModelKey = productThingModelKeyService.getProductThingModelKey(
                        productThingModelKeyDto.getProductId(),
                        productThingModelKeyDto.getModelId(),
                        productThingModelKeyDto.getKeyCode(),
                        productThingModelKeyDto.getStep()
                );
                // 将查询结果转换为 DTO 对象
                ProductThingModelKeyDto resultDto = new ProductThingModelKeyDto();
                BeanUtils.copyProperties(productThingModelKey, resultDto);

                // 记录日志
                log.info("成功获取产品按键模型信息：{}", productThingModelKeyDto);
                // 封装查询结果到通用结果对象中，并返回成功结果
                return CommonResultVo.SUCCESS(resultDto);
            } else {
                // 获取指定产品、模型和按键码的物模型属性按键
                ProductThingModelKey result = productThingModelKeyService.getProductThingModelKey(
                        productThingModelKeyDto.getProductId(),
                        productThingModelKeyDto.getModelId(),
                        productThingModelKeyDto.getKeyCode()
                );
                if (result != null) {
                    // 将查询结果转换为 DTO 对象
                    ProductThingModelKeyDto resultDto = new ProductThingModelKeyDto();
                    BeanUtils.copyProperties(result, resultDto);

                    // 记录日志
                    log.info("成功获取产品按键模型信息：{}", productThingModelKeyDto);
                    // 封装查询结果到通用结果对象中，并返回成功结果
                    return CommonResultVo.SUCCESS(resultDto);
                } else {
                    // 如果查询结果为空，则返回失败消息
                    log.warn("未找到产品按键模型信息：{}", productThingModelKeyDto);
                    return CommonResultVo.FAILURE_MSG("未找到产品按键模型信息");
                }
            }
        } catch (Exception e) {
            // 记录日志
            log.error("获取产品按键模型信息失败：{}", e.getMessage(), e);
            // 返回失败消息，包含异常信息
            return CommonResultVo.FAILURE_MSG("获取产品按键模型信息失败：" + e.getMessage());
        }
    }

    @Override
    public CommonResultVo<List<ProductThingModelKeyDto>> productThingModelKeyList(ProductThingModelKeyDto productThingModelKeyDto) {
        if (productThingModelKeyDto.getModelId() == null || productThingModelKeyDto.getProductId() == null) {
            // 如果条件不符合，直接返回失败消息，不进行后续操作
            return CommonResultVo.FAILURE_MSG("获取按键数据列表失败：参数不完整");
        }
        try {
            // 调用 keyList 方法获取按键数据列表
            List<ProductThingModelKey> keyList = productThingModelKeyService.keyList(productThingModelKeyDto.getProductId(), productThingModelKeyDto.getModelId());
            // 将按键数据列表转换为DTO列表
            List<ProductThingModelKeyDto> keyDtoList = new ArrayList<>();
            for (ProductThingModelKey key : keyList) {
                ProductThingModelKeyDto keyDto = new ProductThingModelKeyDto();
                BeanUtils.copyProperties(key, keyDto);
                keyDtoList.add(keyDto);
            }
            // 封装按键数据列表到通用结果对象中，并返回成功结果
            return CommonResultVo.SUCCESS(keyDtoList);
        } catch (Exception e) {
            // 返回失败消息，包含异常信息
            return CommonResultVo.FAILURE_MSG("获取按键数据列表失败：" + e.getMessage());
        }
    }

    @Override
    public CommonResultVo<List<ProductThingModelKeyDto>> productThingModelKeyListByProductId(String productId) {
        try {
            // 调用 keyList 方法获取按键数据列表
            List<ProductThingModelKey> keyList = productThingModelKeyService.list(new QueryWrapper<>(ProductThingModelKey.builder().productId(productId).build()));
            // 将按键数据列表转换为DTO列表
            List<ProductThingModelKeyDto> keyDtoList = new ArrayList<>();
            for (ProductThingModelKey key : keyList) {
                ProductThingModelKeyDto keyDto = new ProductThingModelKeyDto();
                BeanUtils.copyProperties(key, keyDto);
                keyDtoList.add(keyDto);
            }
            // 封装按键数据列表到通用结果对象中，并返回成功结果
            return CommonResultVo.SUCCESS(keyDtoList);
        } catch (Exception e) {
            // 返回失败消息，包含异常信息
            return CommonResultVo.FAILURE_MSG("获取按键数据列表失败：" + e.getMessage());
        }
    }

    public CommonResultVo<List<ProductInventedDto>> productInventedList(ProductInventedDto productInventedDto) {
        try {
            log.info("开始查询产品发明列表，查询条件：{}", productInventedDto);

            // 构建查询条件
            QueryWrapper<ProductInvented> queryWrapper = new QueryWrapper<>();

            if (productInventedDto != null) {
                if (productInventedDto.getId() != null) {
                    queryWrapper.eq("id", productInventedDto.getId());
                }
                if (productInventedDto.getProductId() != null) {
                    queryWrapper.eq("product_id", productInventedDto.getProductId());
                }
                if (productInventedDto.getProductType() != null) {
                    queryWrapper.eq("product_type", productInventedDto.getProductType());
                }
                if (productInventedDto.getIsShowScene() != null) {
                    queryWrapper.eq("is_show_scene", productInventedDto.getIsShowScene());
                }
                if (productInventedDto.getThingModel() != null) {
                    queryWrapper.eq("thing_model", productInventedDto.getThingModel());
                }
                if (productInventedDto.getCreateTime() != null) {
                    queryWrapper.eq("create_time", productInventedDto.getCreateTime());
                }
                if (productInventedDto.getUpdateTime() != null) {
                    queryWrapper.eq("update_time", productInventedDto.getUpdateTime());
                }
                if (productInventedDto.getAppId() != null) {
                    queryWrapper.eq("app_id", productInventedDto.getAppId());
                }
            }
            // 执行查询
            List<ProductInvented> productList = productInventedService.list(queryWrapper);
            // 转换为DTO列表
            List<ProductInventedDto> productDtoList = new ArrayList<>();
            for (ProductInvented product : productList) {
                ProductInventedDto productDto = new ProductInventedDto();
                BeanUtils.copyProperties(product, productDto);
                productDtoList.add(productDto);
            }
            log.info("查询ProductInvented列表成功，共获取 {} 条数据", productList.size());
            // 返回成功结果
            return CommonResultVo.SUCCESS(productDtoList);
        } catch (Exception e) {
            log.error("查询产品发明列表失败：{}", e.getMessage());
            return CommonResultVo.FAILURE_MSG("获取产品发明列表失败：" + e.getMessage());
        }
    }


    public CommonResultVo<List<ProductModeDto>> productModeList(ProductModeDto productModeDto) {
        try {
            log.info("开始查询产品模式列表，查询条件：{}", productModeDto);

            QueryWrapper<ProductMode> queryWrapper = new QueryWrapper<>();
            if (productModeDto != null) {
                if (productModeDto.getId() != null) {
                    queryWrapper.eq("id", productModeDto.getId());
                }
                if (productModeDto.getProductId() != null) {
                    queryWrapper.eq("product_id", productModeDto.getProductId());
                }
                if (productModeDto.getModeCode() != null) {
                    queryWrapper.eq("mode_code", productModeDto.getModeCode());
                }
                if (productModeDto.getModeName() != null) {
                    queryWrapper.eq("mode_name", productModeDto.getModeName());
                }
                if (productModeDto.getThingModel() != null) {
                    queryWrapper.eq("thing_model", productModeDto.getThingModel());
                }
                if (productModeDto.getCreateTime() != null) {
                    queryWrapper.eq("create_time", productModeDto.getCreateTime());
                }
                if (productModeDto.getUpdateTime() != null) {
                    queryWrapper.eq("update_time", productModeDto.getUpdateTime());
                }
                if (productModeDto.getAppId() != null) {
                    queryWrapper.eq("app_id", productModeDto.getAppId());
                }
            }

            List<ProductMode> modeList = productModeService.list(queryWrapper);

            List<ProductModeDto> modeDtoList = new ArrayList<>();
            for (ProductMode mode : modeList) {
                ProductModeDto modeDto = new ProductModeDto();
                BeanUtils.copyProperties(mode, modeDto);
                modeDtoList.add(modeDto);
            }
            log.info("查询ProductMode列表成功，共获取 {} 条数据", modeList.size());
            return CommonResultVo.SUCCESS(modeDtoList);
        } catch (Exception e) {
            log.error("查询产品模式列表失败：{}", e.getMessage());
            return CommonResultVo.FAILURE_MSG("获取产品模式列表失败：" + e.getMessage());
        }
    }

    @Override
    public CommonResultVo<List<ProductThingModelKeyDto>> keyList(String productId, Long modelId, String appId) {
        try {
            // 判断输入参数是否为空
            if (productId == null || modelId == null || appId == null) {
                log.error("获取产品模型关键信息列表失败：输入参数不能为空");
                return CommonResultVo.FAILURE_MSG("获取产品模型关键信息列表失败：输入参数不能为空");
            }
            // 记录方法调用信息
            log.info("开始获取产品模型关键信息列表，产品ID：{}，模型ID：{}，应用ID：{}", productId, modelId, appId);
            // 调用 service 层方法获取产品模型关键信息列表
            List<ProductThingModelKey> keyList = productThingModelKeyService.keyList(productId, modelId);
            log.info("获取产品模型关键信息列表成功，共获取 {} 条数据", keyList.size());
            // 如果查询到的列表为空，则直接返回失败结果
            if (keyList.isEmpty()) {
                log.warn("获取产品模型关键信息列表为空");
                return CommonResultVo.FAILURE_MSG("获取产品模型关键信息列表为空");
            }
            // 转换为 DTO 列表
            List<ProductThingModelKeyDto> keyDtoList = new ArrayList<>();
            for (ProductThingModelKey key : keyList) {
                ProductThingModelKeyDto keyDto = new ProductThingModelKeyDto();
                BeanUtils.copyProperties(key, keyDto);
                keyDtoList.add(keyDto);
            }
            log.info("获取产品模型关键信息列表成功，共获取 {} 条数据", keyDtoList.size());
            return CommonResultVo.SUCCESS(keyDtoList);
        } catch (Exception e) {
            log.error("获取产品模型关键信息列表失败：{}", e.getMessage());
            // 返回失败的通用结果对象，携带异常信息
            return CommonResultVo.FAILURE_MSG("获取产品模型关键信息列表失败：" + e.getMessage());
        }
    }

}



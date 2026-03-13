package com.lj.iot.device.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lj.iot.device.entity.IrBrandType;
import com.lj.iot.device.mapper.IrBrandTypeMapper;
import com.lj.iot.device.service.IRBrandTypeService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;


import java.util.List;

@Slf4j
@Service
public class BrandTypeServiceImpl extends ServiceImpl<IrBrandTypeMapper, IrBrandType> implements IRBrandTypeService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Autowired
    private IrBrandTypeMapper irBrandTypeMapper;

    /**
     * 获取指定设备类型ID的品牌类型列表
     *
     * @param deviceTypeId 设备类型ID
     * @return 品牌类型列表
     */
    @Override
    public List<IrBrandType> listByDeviceTypeId(Long deviceTypeId, String appId) {
        // 构建缓存键
        String cacheKey = "IrBrandTypeServiceImpl.listByDeviceTypeId:" + deviceTypeId;
        // 从缓存中获取数据
        List<IrBrandType> cachedList = (List<IrBrandType>) redisTemplate.opsForValue().get(cacheKey);
        if (CollectionUtils.isNotEmpty(cachedList)) {
            log.info("Cache hit for listByDeviceTypeId with cache key: {}", cacheKey);
            return cachedList;
        } else {
            log.info("Cache miss for listByDeviceTypeId with cache key: {}", cacheKey);
        }
        // 查询数据库获取数据
        List<IrBrandType> result = irBrandTypeMapper.listByDeviceTypeId(deviceTypeId, appId);
        // 将数据存入缓存
        redisTemplate.opsForValue().set(cacheKey, result);
        log.info("Loaded listByDeviceTypeId from the database and stored in cache with cache key: {}", cacheKey);
        return result;
    }
}

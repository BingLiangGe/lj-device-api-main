package com.lj.iot.device.web.feign;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.lj.iot.common.base.dto.PagingDto;
import com.lj.iot.common.base.vo.CommonResultVo;
import com.lj.iot.device.entity.IrData;
import com.lj.iot.device.entity.JDat;
import com.lj.iot.device.service.IrDataService;
import com.lj.iot.device.service.JDatService;
import com.lj.iot.feign.device.JDataApiFeignClient;
import com.lj.iot.feign.device.dto.IrDataDto;
import com.lj.iot.feign.device.dto.JDatDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
public class InnnerJDataController implements JDataApiFeignClient {

    @Autowired
    private IrDataService irDataService;
    @Autowired
    private JDatService jDatService;


    @Override
    public CommonResultVo<JDatDto> getByTags(String tag) {
        try {
            // 创建查询条件对象
            QueryWrapper<JDat> queryWrapper = new QueryWrapper<>();
            // 设置查询条件：tag 字段等于指定的 tag 值
            queryWrapper.eq("tag", tag);
            // 查询数据库获取符合条件的数据
            JDat jData = jDatService.getOne(queryWrapper);

            if (jData != null) {
                // 将查询到的数据转换为 DTO 对象
                JDatDto jDatDto = new JDatDto();
                BeanUtils.copyProperties(jData, jDatDto);

                // 返回成功的通用结果对象，并包含查询到的 DTO 对象
                return CommonResultVo.SUCCESS(jDatDto);
            } else {
                // 如果未找到符合条件的数据，返回失败消息
                return CommonResultVo.FAILURE_MSG("未找到符合条件的数据");
            }
        } catch (Exception e) {
            // 捕获异常并返回包含异常信息的失败消息
            log.error("查询数据失败：{}", e.getMessage());
            return CommonResultVo.FAILURE_MSG("查询数据失败：" + e.getMessage());
        }
    }

    @Override
    public CommonResultVo<List<IrDataDto>> irDataList(String fileId) {
        try {
            // 创建查询条件对象
            QueryWrapper<IrData> queryWrapper = new QueryWrapper<>();
            // 设置查询条件：fileId 字段等于传入的 fileId 参数
            queryWrapper.eq("file_id", fileId);

            // 查询数据库获取符合条件的数据列表
            List<IrData> irDataList = irDataService.list(queryWrapper);

            // 将查询到的数据列表转换为 DTO 列表
            List<IrDataDto> irDataDtoList = new ArrayList<>();
            for (IrData irData : irDataList) {
                IrDataDto irDataDto = new IrDataDto();
                BeanUtils.copyProperties(irData, irDataDto);
                irDataDtoList.add(irDataDto);
            }
            // 返回成功的通用结果对象，并包含查询到的 DTO 列表
            return CommonResultVo.SUCCESS(irDataDtoList);
        } catch (Exception e) {
            // 捕获异常并返回包含异常信息的失败消息
            log.error("查询IR数据列表失败：{}", e.getMessage());
            return CommonResultVo.FAILURE_MSG("查询IR数据列表失败：" + e.getMessage());
        }
    }

    @Override
    public CommonResultVo<List<JDatDto>> selectAoksJdata() {
        return null;
    }


    @Override
    public CommonResultVo<PagingDto<JDatDto>> pageByTags(Integer pageNum, Integer pageSize, String keyword) {
        return null;
    }

    @Override
    public CommonResultVo<List<JDatDto>> getByTagList(String tags) {
        return null;
    }


}

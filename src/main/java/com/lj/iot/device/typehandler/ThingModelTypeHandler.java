package com.lj.iot.device.typehandler;

import com.alibaba.fastjson.JSON;
import com.lj.iot.common.base.dto.ThingModel;
import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * 自定义 MyBatis TypeHandler，用于将 ThingModel 对象转换为 JSON 字符串存储到数据库中，
 * 并在查询时将 JSON 字符串转换回 ThingModel 对象。
 */
public class ThingModelTypeHandler extends BaseTypeHandler<ThingModel> {

    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, ThingModel parameter, JdbcType jdbcType) throws SQLException {
        // 将 ThingModel 对象转换为 JSON 字符串，并设置到 PreparedStatement 中
        ps.setString(i, JSON.toJSONString(parameter));
    }

    @Override
    public ThingModel getNullableResult(ResultSet rs, String columnName) throws SQLException {
        // 从 ResultSet 中获取 JSON 字符串，并将其转换为 ThingModel 对象
        return JSON.parseObject(rs.getString(columnName), ThingModel.class);
    }

    @Override
    public ThingModel getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        // 从 ResultSet 中获取 JSON 字符串，并将其转换为 ThingModel 对象
        return JSON.parseObject(rs.getString(columnIndex), ThingModel.class);
    }

    @Override
    public ThingModel getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        // 从 CallableStatement 中获取 JSON 字符串，并将其转换为 ThingModel 对象
        return JSON.parseObject(cs.getString(columnIndex), ThingModel.class);
    }
}

package com.neusoft.nepm.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.nepm.dto.AqiDistributeTotalStatisDto;
import com.neusoft.nepm.dto.AqiTrendTotalStatisDto;
import com.neusoft.nepm.dto.ProvinceItemTotalStatisDto;
import com.neusoft.nepm.po.Statistics;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface StatisticsMapper extends BaseMapper<Statistics> {

    /**
     * 省分组分项检查统计
     */
    @Select("SELECT " +
            "    gp.province_id as provinceCode, " +
            "    gp.province_abbr as provinceShort, " +
            "    gp.province_name as provinceName, " +
            "    SUM(CASE WHEN s.so2_level >= 3 THEN 1 ELSE 0 END) as so2Exceed, " +
            "    SUM(CASE WHEN s.co_level >= 3 THEN 1 ELSE 0 END) as coExceed, " +
            "    SUM(CASE WHEN s.spm_level >= 3 THEN 1 ELSE 0 END) as spmExceed, " +
            "    SUM(CASE WHEN s.aqi_id >= 3 THEN 1 ELSE 0 END) as aqiExceed " +
            "FROM statistics s " +
            "LEFT JOIN grid_province gp ON s.province_id = gp.province_id " +
            "GROUP BY s.province_id, gp.province_id, gp.province_abbr, gp.province_name " +
            "ORDER BY gp.province_id")
    List<ProvinceItemTotalStatisDto> selectProvinceStatis();

    /**
     * AQI等级分布统计
     */
    @Select("SELECT " +
            "    a.aqi_id as aqiId, " +
            "    a.chinese_explain as aqiName, " +
            "    COUNT(*) as count " +
            "FROM statistics s " +
            "LEFT JOIN aqi a ON s.aqi_id = a.aqi_id " +
            "GROUP BY a.aqi_id, a.chinese_explain " +
            "ORDER BY a.aqi_id")
    List<AqiDistributeTotalStatisDto> selectAqiDistributeStatis();

    /**
     * 近12个月超标趋势统计
     */
    @Select("SELECT " +
            "    DATE_FORMAT(CONCAT(s.confirm_date, ' ', s.confirm_time), '%Y-%m') as month, " +
            "    COUNT(*) as exceedCount " +
            "FROM statistics s " +
            "WHERE s.aqi_id >= 3 " +
            "AND s.confirm_date >= DATE_SUB(CURDATE(), INTERVAL 12 MONTH) " +
            "GROUP BY DATE_FORMAT(CONCAT(s.confirm_date, ' ', s.confirm_time), '%Y-%m') " +
            "ORDER BY month DESC")
    List<AqiTrendTotalStatisDto> selectTrendStatis();

    /**
     * 查询已覆盖的省份数量（去重）
     */
    @Select("SELECT COUNT(DISTINCT province_id) FROM statistics")
    Long selectDistinctProvinceCount();

    /**
     * 查询已覆盖的城市数量（去重）
     */
    @Select("SELECT COUNT(DISTINCT city_id) FROM statistics")
    Long selectDistinctCityCount();
}
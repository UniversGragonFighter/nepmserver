package com.neusoft.nepm.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.nepm.dto.ProvinceItemTotalStatisDto;
import com.neusoft.nepm.po.Supervisor;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SupervisorMapper extends BaseMapper<Supervisor> {
    @Select("SELECT " +
            "    gp.province_id as provinceCode, " +
            "    gp.province_abbr as provinceShort, " +
            "    gp.province_name as provinceName, " +
            "    SUM(CASE WHEN s.so2_level >= 3 THEN 1 ELSE 0 END) as so2Exceed, " +
            "    SUM(CASE WHEN s.co_level >= 3 THEN 1 ELSE 0 END) as coExceed, " +
            "    SUM(CASE WHEN s.spm_level >= 3 THEN 1 ELSE 0 END) as spmExceed, " +
            "    SUM(CASE WHEN s.aqi_id >= 3 THEN 1 ELSE 0 END) as aqiExceed " +
            "FROM statistics s " +
            "RIGHT JOIN grid_province gp ON s.province_id = gp.province_id " +
            "GROUP BY gp.province_id, gp.province_abbr, gp.province_name " +
            "ORDER BY aqiExceed DESC")
    List<ProvinceItemTotalStatisDto> selectProvinceStatis();
}
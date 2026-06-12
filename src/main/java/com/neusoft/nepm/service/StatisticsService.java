package com.neusoft.nepm.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.neusoft.nepm.dto.*;
import com.neusoft.nepm.po.Statistics;
import java.util.List;

public interface StatisticsService {

    int save(Statistics statistics);

    IPage<Statistics> pageQuery(StatisPageRequestDto dto);


    Statistics getById(Integer id);


    List<ProvinceItemTotalStatisDto> listProvinceItemTotalStatis();


    List<AqiDistributeTotalStatisDto> listAqiDistributeTotalStatis();


    List<AqiTrendTotalStatisDto> listAqiTrendTotalStatis();


    Long getAqiCount();


    Long getAqiGoodCount();


    String getProvinceCoverage();


    String getCityCoverage();
}
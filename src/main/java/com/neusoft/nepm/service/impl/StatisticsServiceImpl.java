package com.neusoft.nepm.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.neusoft.nepm.dto.*;
import com.neusoft.nepm.mapper.StatisticsMapper;
import com.neusoft.nepm.po.Statistics;
import com.neusoft.nepm.service.StatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class StatisticsServiceImpl implements StatisticsService {

    @Autowired
    private StatisticsMapper statisticsMapper;

    // 常量：省份总数（接口文档要求）
    private static final int TOTAL_PROVINCES = 34;
    // 常量：城市总数（接口文档要求）
    private static final int TOTAL_CITIES = 106;

    @Override
    public int save(Statistics statistics) {
        return statisticsMapper.insert(statistics);
    }

    @Override
    public IPage<Statistics> pageQuery(StatisPageRequestDto dto) {
        Page<Statistics> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<Statistics> wrapper = new LambdaQueryWrapper<>();

        if (dto.getProvinceId() != null) {
            wrapper.eq(Statistics::getProvinceId, dto.getProvinceId());
        }
        if (dto.getCityId() != null) {
            wrapper.eq(Statistics::getCityId, dto.getCityId());
        }
        if (dto.getAqiId() != null) {
            wrapper.eq(Statistics::getAqiId, dto.getAqiId());
        }
        if (StringUtils.hasText(dto.getStartDate())) {
            wrapper.ge(Statistics::getConfirmDate, dto.getStartDate());
        }
        if (StringUtils.hasText(dto.getEndDate())) {
            wrapper.le(Statistics::getConfirmDate, dto.getEndDate());
        }

        wrapper.orderByDesc(Statistics::getConfirmDate, Statistics::getConfirmTime);
        return statisticsMapper.selectPage(page, wrapper);
    }

    @Override
    public Statistics getById(Integer id) {
        return statisticsMapper.selectById(id);
    }

    @Override
    public List<ProvinceItemTotalStatisDto> listProvinceItemTotalStatis() {
        return statisticsMapper.selectProvinceStatis();
    }

    @Override
    public List<AqiDistributeTotalStatisDto> listAqiDistributeTotalStatis() {
        List<AqiDistributeTotalStatisDto> list = statisticsMapper.selectAqiDistributeStatis();
        // 计算占比
        Long total = getAqiCount();
        if (total != null && total > 0) {
            for (AqiDistributeTotalStatisDto dto : list) {
                double percentage = (double) dto.getCount() / total * 100;
                dto.setPercentage(String.format("%.1f%%", percentage));
            }
        }
        return list;
    }

    @Override
    public List<AqiTrendTotalStatisDto> listAqiTrendTotalStatis() {
        List<AqiTrendTotalStatisDto> list = statisticsMapper.selectTrendStatis();
        // 补齐最近12个月（如果没有数据的月份，exceedCount为0）
        return fillMissingMonths(list);
    }

    @Override
    public Long getAqiCount() {
        return statisticsMapper.selectCount(null);
    }

    @Override
    public Long getAqiGoodCount() {
        // 优良数据：aqi_id <= 2
        LambdaQueryWrapper<Statistics> wrapper = new LambdaQueryWrapper<>();
        wrapper.le(Statistics::getAqiId, 2);
        return statisticsMapper.selectCount(wrapper);
    }

    @Override
    public String getProvinceCoverage() {
        Long covered = statisticsMapper.selectDistinctProvinceCount();
        double rate = covered != null ? (double) covered / TOTAL_PROVINCES * 100 : 0;
        return String.format("%.1f%%", rate);
    }

    @Override
    public String getCityCoverage() {
        Long covered = statisticsMapper.selectDistinctCityCount();
        double rate = covered != null ? (double) covered / TOTAL_CITIES * 100 : 0;
        return String.format("%.1f%%", rate);
    }

    /**
     * 补齐最近12个月的月份数据
     */
    private List<AqiTrendTotalStatisDto> fillMissingMonths(List<AqiTrendTotalStatisDto> list) {
        List<AqiTrendTotalStatisDto> result = new ArrayList<>();
        LocalDate now = LocalDate.now();

        for (int i = 11; i >= 0; i--) {
            LocalDate monthDate = now.minusMonths(i);
            String month = monthDate.format(DateTimeFormatter.ofPattern("yyyy-MM"));

            AqiTrendTotalStatisDto dto = list.stream()
                    .filter(item -> item.getMonth() != null && item.getMonth().equals(month))
                    .findFirst()
                    .orElse(null);

            if (dto == null) {
                dto = new AqiTrendTotalStatisDto();
                dto.setMonth(month);
                dto.setExceedCount(0L);
            }
            result.add(dto);
        }
        return result;
    }
}
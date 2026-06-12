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
import java.util.stream.Collectors;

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
        // 查询各省的超标数据（aqi_id >= 3 表示超标：轻度、中度、重度、严重）
        List<ProvinceItemTotalStatisDto> list = statisticsMapper.selectProvinceStatis();
        // 计算超标率
        for (ProvinceItemTotalStatisDto dto : list) {
            if (dto.getTotalCount() != null && dto.getTotalCount() > 0) {
                double rate = (double) dto.getExceedCount() / dto.getTotalCount() * 100;
                dto.setExceedRate(String.format("%.1f%%", rate));
            } else {
                dto.setExceedRate("0%");
            }
        }
        return list;
    }

    @Override
    public List<AqiDistributeTotalStatisDto> listAqiDistributeTotalStatis() {
        return statisticsMapper.selectAqiDistributeStatis();
    }

    @Override
    public List<AqiTrendTotalStatisDto> listAqiTrendTotalStatis() {
        // 获取近12个月的超标趋势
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
        // 查询已覆盖的省份数量
        Long covered = statisticsMapper.selectDistinctProvinceCount();
        double rate = (double) covered / TOTAL_PROVINCES * 100;
        return String.format("%.1f%%", rate);
    }

    @Override
    public String getCityCoverage() {
        // 查询已覆盖的城市数量
        Long covered = statisticsMapper.selectDistinctCityCount();
        double rate = (double) covered / TOTAL_CITIES * 100;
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
                    .filter(item -> item.getMonth().equals(month))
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
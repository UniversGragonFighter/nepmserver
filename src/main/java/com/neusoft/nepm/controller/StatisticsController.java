package com.neusoft.nepm.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.neusoft.nepm.dto.*;
import com.neusoft.nepm.po.Statistics;
import com.neusoft.nepm.service.StatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/statistics")
public class StatisticsController {

    @Autowired
    private StatisticsService statisticsService;

    /**
     * 1. 保存网格员提交的AQI确认信息
     */
    @PostMapping("/saveStatistics")
    public Result<Integer> saveStatistics(@RequestBody Statistics statistics) {
        int result = statisticsService.save(statistics);
        return result > 0 ? Result.success(result) : Result.error("保存失败");
    }

    /**
     * 2. 分页查询确认AQI信息
     */
    @PostMapping("/listStatisticsPage")
    public Result<PageResponseDto<Statistics>> listStatisticsPage(@RequestBody StatisPageRequestDto dto) {
        IPage<Statistics> page = statisticsService.pageQuery(dto);
        PageResponseDto<Statistics> response = new PageResponseDto<>();
        response.setTotal(page.getTotal());
        response.setPages(page.getPages());
        response.setPageNum((int) page.getCurrent());
        response.setPageSize((int) page.getSize());
        response.setList(page.getRecords());
        return Result.success(response);
    }

    /**
     * 3. 根据主键查询确认AQI信息
     */
    @PostMapping("/getStatisticsById")
    public Result<Statistics> getStatisticsById(@RequestBody Statistics statistics) {
        Statistics result = statisticsService.getById(statistics.getId());
        return result != null ? Result.success(result) : Result.error(404, "数据不存在");
    }

    /**
     * 4. 省分组AQI超标累计统计
     */
    @PostMapping("/listProvinceItemTotalStatis")
    public Result<List<ProvinceItemTotalStatisDto>> listProvinceItemTotalStatis() {
        List<ProvinceItemTotalStatisDto> list = statisticsService.listProvinceItemTotalStatis();
        return Result.success(list);
    }

    /**
     * 5. AQI等级分布统计
     */
    @PostMapping("/listAqiDistributeTotalStatis")
    public Result<List<AqiDistributeTotalStatisDto>> listAqiDistributeTotalStatis() {
        List<AqiDistributeTotalStatisDto> list = statisticsService.listAqiDistributeTotalStatis();
        return Result.success(list);
    }

    /**
     * 6. 近12个月AQI超标趋势统计
     */
    @PostMapping("/listAqiTrendTotalStatis")
    public Result<List<AqiTrendTotalStatisDto>> listAqiTrendTotalStatis() {
        List<AqiTrendTotalStatisDto> list = statisticsService.listAqiTrendTotalStatis();
        return Result.success(list);
    }

    /**
     * 7. 查询确认AQI数据总数量
     */
    @PostMapping("/getAqiCount")
    public Result<Long> getAqiCount() {
        Long count = statisticsService.getAqiCount();
        return Result.success(count);
    }

    /**
     * 8. 查询AQI优良数据数量
     */
    @PostMapping("/getAqiGoodCount")
    public Result<Long> getAqiGoodCount() {
        Long count = statisticsService.getAqiGoodCount();
        return Result.success(count);
    }

    /**
     * 9. 查询省份网格全国覆盖率
     */
    @PostMapping("/getProvinceCoverage")
    public Result<String> getProvinceCoverage() {
        String coverage = statisticsService.getProvinceCoverage();
        return Result.success(coverage);
    }

    /**
     * 10. 查询城市网格全国覆盖率
     */
    @PostMapping("/getCityCoverage")
    public Result<String> getCityCoverage() {
        String coverage = statisticsService.getCityCoverage();
        return Result.success(coverage);
    }
}
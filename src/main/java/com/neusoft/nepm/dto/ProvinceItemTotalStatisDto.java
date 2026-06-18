package com.neusoft.nepm.dto;

import lombok.Data;

//省分组污染物超标累计统计响应DTO

@Data
public class ProvinceItemTotalStatisDto {
    private String provinceCode;    // 省编号
    private String provinceShort;   // 省简称
    private String provinceName;    // 省名称
    private Long so2Exceed;         // SO₂超标累计
    private Long coExceed;          // CO超标累计
    private Long spmExceed;         // PM2.5超标累计
    private Long aqiExceed;         // AQI超标累计
}
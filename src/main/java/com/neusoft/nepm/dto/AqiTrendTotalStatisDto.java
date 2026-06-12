package com.neusoft.nepm.dto;

import lombok.Data;

@Data
public class AqiTrendTotalStatisDto {
    private String month;          // 月份 (yyyy-MM)
    private Long exceedCount;      // 超标数
}
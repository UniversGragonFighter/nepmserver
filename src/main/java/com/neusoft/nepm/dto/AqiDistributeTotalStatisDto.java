package com.neusoft.nepm.dto;

import lombok.Data;

@Data
public class AqiDistributeTotalStatisDto {
    private Integer aqiId;         // AQI等级ID
    private String aqiName;        // AQI等级名称
    private Long count;            // 数量
    private String percentage;     // 占比
}
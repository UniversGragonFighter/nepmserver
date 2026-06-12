package com.neusoft.nepm.dto;

import lombok.Data;

@Data
public class AfPageRequestDto {
    private Integer pageNum = 1;
    private Integer pageSize = 10;
    private Integer provinceId;
    private Integer cityId;
    private Integer estimatedGrade;
    private Integer state;
    private String startDate;
    private String endDate;
}
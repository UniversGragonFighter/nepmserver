package com.neusoft.nepm.dto;

import lombok.Data;
import java.util.List;

@Data
public class PageResponseDto<T> {
    private Long total;          // 总记录数
    private Long pages;          // 总页数
    private Integer pageNum;     // 当前页码
    private Integer pageSize;    // 每页条数
    private List<T> list;        // 数据列表
}
package com.neusoft.nepm.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 系统网格覆盖市区域表
 */
@Data
@TableName("grid_city")
public class GridCity {

    @TableId(type = IdType.AUTO)
    private Integer cityId;        // 系统网格覆盖市区域编号

    private String cityName;       // 系统网格覆盖市区域名称

    private Integer provinceId;    // 所属省区域编号（FK）

    private String remarks;        // 备注
}
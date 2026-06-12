package com.neusoft.nepm.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 空气质量监测数据统计表
 */

@Data
@TableName("statistics")
public class Statistics {

    @TableId(type = IdType.AUTO)
    private Integer id;            // 统计信息编号

    private Integer provinceId;    // 所属省区域编号

    private Integer cityId;        // 所属市区域编号

    private String address;        // 反馈信息所在区域详细地址

    private Integer so2Value;      // 实测空气二氧化硫浓度值（单位：μg/m³）

    private Integer so2Level;      // 空气二氧化硫指数级别

    private Integer coValue;       // 实测空气一氧化碳浓度值（单位：μg/m³）

    private Integer coLevel;       // 空气一氧化碳指数级别

    private Integer spmValue;      // 实测空气悬浮颗粒物浓度值（单位：μg/m³）

    private Integer spmLevel;      // 空气PM2.5指数级别

    private Integer aqiId;         // 实测空气质量指数级别

    private String confirmDate;    // 确认日期

    private String confirmTime;    // 确认时间

    private String gmId;           // 所属网格员编号

    private String fdId;           // 反馈信息编号（公众监督员电话号码）

    private String information;    // 反馈信息描述

    private String remarks;        // 备注
}
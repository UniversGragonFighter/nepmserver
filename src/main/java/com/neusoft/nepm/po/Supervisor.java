package com.neusoft.nepm.po;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 公众监督员表
 */
@Data
@TableName("supervisor")
public class Supervisor {

    @TableId
    private String telId;         // 公众监督员编号（手机号码）

    private String password;      // 公众监督员登录密码

    private String realName;      // 公众监督员真实姓名

    private String birthday;      // 公众监督员出生日期

    private Integer sex;          // 性别（1：男；0：女）

    private String remarks;       // 备注
}
package com.neusoft.nepm.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 系统管理员表
 */
@Data
@TableName("admins")
public class Admins {

    @TableId(type = IdType.AUTO)
    private Integer adminId;      // 系统管理员编号

    private String adminCode;     // 系统管理员登录编码

    private String password;      // 系统管理员密码

    private String remarks;       // 备注
}
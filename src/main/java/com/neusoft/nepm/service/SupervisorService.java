package com.neusoft.nepm.service;

import com.neusoft.nepm.po.Supervisor;

/**
 * 公众监督员 Service 接口
 */
public interface SupervisorService {

    /**
     * 根据手机号查询公众监督员（用于注册时验证）
     * @return 监督员信息（不存在则返回null）
     */
    Supervisor getById(String telId);

    /**
     * 注册：保存公众监督员信息
     * @return 受影响行数
     */
    int save(Supervisor supervisor);

    /**
     * 登录：根据手机号和密码查询
     * @return 监督员信息（账号密码不匹配则返回null）
     */
    Supervisor getByIdAndPass(String telId, String password);
}
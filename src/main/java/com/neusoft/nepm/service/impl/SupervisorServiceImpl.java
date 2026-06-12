package com.neusoft.nepm.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.neusoft.nepm.mapper.SupervisorMapper;
import com.neusoft.nepm.po.Supervisor;
import com.neusoft.nepm.service.SupervisorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SupervisorServiceImpl implements SupervisorService {

    @Autowired
    private SupervisorMapper supervisorMapper;

    @Override
    public Supervisor getById(String telId) {
        // 根据手机号查询
        return supervisorMapper.selectById(telId);
    }

    @Override
    public int save(Supervisor supervisor) {
        // 插入新用户（手机号作为主键）
        return supervisorMapper.insert(supervisor);
    }

    @Override
    public Supervisor getByIdAndPass(String telId, String password) {
        // 构造查询条件：手机号 = ? AND 密码 = ?
        LambdaQueryWrapper<Supervisor> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Supervisor::getTelId, telId)
                .eq(Supervisor::getPassword, password);
        return supervisorMapper.selectOne(wrapper);
    }
}
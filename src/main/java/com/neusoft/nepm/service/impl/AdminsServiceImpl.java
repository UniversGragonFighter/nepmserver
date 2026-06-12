package com.neusoft.nepm.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.neusoft.nepm.mapper.AdminsMapper;
import com.neusoft.nepm.po.Admins;
import com.neusoft.nepm.service.AdminsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminsServiceImpl implements AdminsService {

    @Autowired
    private AdminsMapper adminsMapper;

    @Override
    public Admins login(String adminCode, String password) {

        LambdaQueryWrapper<Admins> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Admins::getAdminCode, adminCode)
                .eq(Admins::getPassword, password);
        return adminsMapper.selectOne(wrapper);
    }
}

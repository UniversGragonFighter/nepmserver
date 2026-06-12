package com.neusoft.nepm.service;

import com.neusoft.nepm.po.Admins;

public interface AdminsService {
    Admins login(String adminCode, String password);
}
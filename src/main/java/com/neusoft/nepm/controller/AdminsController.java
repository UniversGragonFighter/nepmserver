package com.neusoft.nepm.controller;

import com.neusoft.nepm.dto.Result;
import com.neusoft.nepm.po.Admins;
import com.neusoft.nepm.service.AdminsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admins")
public class AdminsController {

    @Autowired
    private AdminsService adminsService;

    @PostMapping("/getAdminsByCode")
    public Result<Admins> getAdminsByCode(@RequestBody Admins admins) {
        Admins result = adminsService.login(admins.getAdminCode(), admins.getPassword());
        if (result != null) {
            result.setPassword("******");
            return Result.success(result);
        }
        return Result.error(401, "管理员编码或密码错误");
    }
}
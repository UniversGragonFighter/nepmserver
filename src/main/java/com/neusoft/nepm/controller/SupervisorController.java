package com.neusoft.nepm.controller;

import com.neusoft.nepm.dto.Result;
import com.neusoft.nepm.po.Supervisor;
import com.neusoft.nepm.service.SupervisorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/supervisor")
public class SupervisorController {

    @Autowired
    private SupervisorService supervisorService;

    @PostMapping("/getSupervisorById")
    public Result<Supervisor> getSupervisorById(@RequestBody Supervisor supervisor) {
        Supervisor result = supervisorService.getById(supervisor.getTelId());
        if (result != null) {
            return Result.success(result);
        }
        return Result.error(404, "手机号未注册");
    }

    @PostMapping("/saveSupervisor")
    public Result<Integer> saveSupervisor(@RequestBody Supervisor supervisor) {
        Supervisor existing = supervisorService.getById(supervisor.getTelId());
        if (existing != null) {
            return Result.error(400, "手机号已注册");
        }
        int result = supervisorService.save(supervisor);
        return result > 0 ? Result.success(result) : Result.error("注册失败");
    }

    @PostMapping("/getSupervisorByIdByPass")
    public Result<Supervisor> getSupervisorByIdByPass(@RequestBody Supervisor supervisor) {
        Supervisor result = supervisorService.getByIdAndPass(supervisor.getTelId(), supervisor.getPassword());
        if (result != null) {
            result.setPassword("******");
            return Result.success(result);
        }
        return Result.error(401, "手机号或密码错误");
    }
}
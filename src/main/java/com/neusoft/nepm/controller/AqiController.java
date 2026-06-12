package com.neusoft.nepm.controller;

import com.neusoft.nepm.dto.Result;
import com.neusoft.nepm.po.Aqi;
import com.neusoft.nepm.service.AqiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/aqi")
public class AqiController {

    @Autowired
    private AqiService aqiService;

    @PostMapping("/listAqiAll")
    public Result<List<Aqi>> listAqiAll() {
        List<Aqi> list = aqiService.getAllAqi();
        return Result.success(list);
    }
}
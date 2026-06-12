package com.neusoft.nepm.controller;

import com.neusoft.nepm.dto.Result;
import com.neusoft.nepm.po.GridCity;
import com.neusoft.nepm.service.GridCityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/gridCity")
public class GridCityController {

    @Autowired
    private GridCityService gridCityService;

    @PostMapping("/listGridCityByProvinceId")
    public Result<List<GridCity>> listGridCityByProvinceId(@RequestBody GridCity gridCity) {
        List<GridCity> list = gridCityService.listByProvinceId(gridCity.getProvinceId());
        return Result.success(list);
    }
}
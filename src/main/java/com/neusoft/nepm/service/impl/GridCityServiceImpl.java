package com.neusoft.nepm.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.neusoft.nepm.mapper.GridCityMapper;
import com.neusoft.nepm.po.GridCity;
import com.neusoft.nepm.service.GridCityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GridCityServiceImpl implements GridCityService {

    @Autowired
    private GridCityMapper gridCityMapper;

    @Override
    public List<GridCity> listByProvinceId(Integer provinceId) {

        LambdaQueryWrapper<GridCity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(GridCity::getProvinceId, provinceId);
        return gridCityMapper.selectList(wrapper);
    }
}

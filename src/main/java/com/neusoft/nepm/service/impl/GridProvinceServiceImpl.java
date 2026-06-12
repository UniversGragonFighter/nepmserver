package com.neusoft.nepm.service.impl;

import com.neusoft.nepm.mapper.GridProvinceMapper;
import com.neusoft.nepm.po.GridProvince;
import com.neusoft.nepm.service.GridProvinceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GridProvinceServiceImpl implements GridProvinceService {
    @Autowired
    private GridProvinceMapper gridProvinceMapper;

    @Override
    public List<GridProvince> findAllGridProvince() {
        return gridProvinceMapper.selectList(null);
    }
}

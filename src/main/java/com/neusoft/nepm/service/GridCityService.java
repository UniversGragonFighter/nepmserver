package com.neusoft.nepm.service;

import com.neusoft.nepm.po.GridCity;

import java.util.List;

public interface GridCityService {
    List<GridCity> listByProvinceId(Integer provinceId);
}

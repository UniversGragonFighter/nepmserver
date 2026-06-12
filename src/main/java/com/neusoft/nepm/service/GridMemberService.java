package com.neusoft.nepm.service;

import com.neusoft.nepm.po.GridMember;
import java.util.List;


public interface GridMemberService {


    GridMember login(String gmCode, String password);
    List<GridMember> listByProvinceAndCity(Integer provinceId, Integer cityId, Integer state);
}
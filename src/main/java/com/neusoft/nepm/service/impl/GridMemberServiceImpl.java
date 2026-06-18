package com.neusoft.nepm.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.neusoft.nepm.mapper.GridMemberMapper;
import com.neusoft.nepm.po.GridMember;
import com.neusoft.nepm.service.GridMemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GridMemberServiceImpl implements GridMemberService {
    @Autowired
    private GridMemberMapper gridMemberMapper;
    @Override
    public GridMember login(String gmCode, String password) {

        LambdaQueryWrapper<GridMember> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(GridMember::getGmCode, gmCode)
                .eq(GridMember::getPassword, password);
        return gridMemberMapper.selectOne(wrapper);
    }

    @Override
    public List<GridMember> listByProvinceAndCity(Integer provinceId, Integer cityId, Integer state) {

        LambdaQueryWrapper<GridMember> wrapper = new LambdaQueryWrapper<>();
        if (provinceId != null) {
            wrapper.eq(GridMember::getProvinceId, provinceId);
        }
        if (cityId != null) {
            wrapper.eq(GridMember::getCityId, cityId);
        }
        if (state != null) {
            wrapper.eq(GridMember::getState, state);
        }

        return gridMemberMapper.selectList(wrapper);
    }

    @Override
    public List<GridMember> listRemoteMembers(Integer provinceId, Integer cityId, Integer state) {
        LambdaQueryWrapper<GridMember> wrapper = new LambdaQueryWrapper<>();

        // 排除本省（province_id != provinceId）
        if (provinceId != null) {
            wrapper.ne(GridMember::getProvinceId, provinceId);
        }

        // 状态过滤
        if (state != null) {
            wrapper.eq(GridMember::getState, state);
        }

        return gridMemberMapper.selectList(wrapper);
    }
}

package com.neusoft.nepm.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.neusoft.nepm.po.GridMember;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface GridMemberMapper extends BaseMapper<GridMember> {
    // BaseMapper 已提供基本 CRUD 方法
}
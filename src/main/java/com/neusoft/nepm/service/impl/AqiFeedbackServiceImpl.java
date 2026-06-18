package com.neusoft.nepm.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.neusoft.nepm.dto.AfPageRequestDto;
import com.neusoft.nepm.mapper.AqiFeedbackMapper;
import com.neusoft.nepm.po.AqiFeedback;
import com.neusoft.nepm.service.AqiFeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import java.util.List;

@Service
public class AqiFeedbackServiceImpl implements AqiFeedbackService {

    @Autowired
    private AqiFeedbackMapper aqiFeedbackMapper;

    @Override
    public int save(AqiFeedback feedback) {
        return aqiFeedbackMapper.insert(feedback);
    }

    @Override
    public List<AqiFeedback> listByTelId(String telId) {
        LambdaQueryWrapper<AqiFeedback> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AqiFeedback::getTelId, telId)
                .orderByDesc(AqiFeedback::getAfDate, AqiFeedback::getAfTime);
        return aqiFeedbackMapper.selectList(wrapper);
    }

    @Override
    public IPage<AqiFeedback> pageQuery(AfPageRequestDto dto) {
        Page<AqiFeedback> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<AqiFeedback> wrapper = new LambdaQueryWrapper<>();

        if (dto.getProvinceId() != null) {
            wrapper.eq(AqiFeedback::getProvinceId, dto.getProvinceId());
        }
        if (dto.getCityId() != null) {
            wrapper.eq(AqiFeedback::getCityId, dto.getCityId());
        }
        if (dto.getEstimatedGrade() != null) {
            wrapper.eq(AqiFeedback::getEstimatedGrade, dto.getEstimatedGrade());
        }
        if (dto.getState() != null) {
            wrapper.eq(AqiFeedback::getState, dto.getState());
        }
        if (StringUtils.hasText(dto.getStartDate())) {
            wrapper.ge(AqiFeedback::getAfDate, dto.getStartDate());
        }
        if (StringUtils.hasText(dto.getEndDate())) {
            wrapper.le(AqiFeedback::getAfDate, dto.getEndDate());
        }

        wrapper.orderByDesc(AqiFeedback::getAfDate, AqiFeedback::getAfTime);
        return aqiFeedbackMapper.selectPage(page, wrapper);
    }

    @Override
    public AqiFeedback getById(Integer afId) {
        return aqiFeedbackMapper.selectById(afId);
    }

    @Override
    public int updateAssign(AqiFeedback feedback) {
        AqiFeedback updateEntity = new AqiFeedback();
        updateEntity.setAfId(feedback.getAfId());
        updateEntity.setGmId(feedback.getGmId());
        updateEntity.setAssignDate(feedback.getAssignDate());
        updateEntity.setAssignTime(feedback.getAssignTime());
        updateEntity.setState(1);
        return aqiFeedbackMapper.updateById(updateEntity);
    }

    @Override
    public List<AqiFeedback> listByGmId(String gmId) {
        LambdaQueryWrapper<AqiFeedback> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AqiFeedback::getGmId, gmId)
                .ne(AqiFeedback::getState, 2)  // state != 2（排除已确认）
                .orderByDesc(AqiFeedback::getAssignDate, AqiFeedback::getAssignTime);
        return aqiFeedbackMapper.selectList(wrapper);
    }

    @Override
    public int updateState(Integer afId, Integer state) {
        AqiFeedback feedback = new AqiFeedback();
        feedback.setAfId(afId);
        feedback.setState(state);
        return aqiFeedbackMapper.updateById(feedback);
    }
}
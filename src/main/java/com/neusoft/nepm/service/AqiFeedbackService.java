package com.neusoft.nepm.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.neusoft.nepm.dto.AfPageRequestDto;
import com.neusoft.nepm.po.AqiFeedback;
import java.util.List;

public interface AqiFeedbackService {
    int save(AqiFeedback feedback);
    List<AqiFeedback> listByTelId(String telId);
    IPage<AqiFeedback> pageQuery(AfPageRequestDto dto);
    AqiFeedback getById(Integer afId);
    int updateAssign(AqiFeedback feedback);
    List<AqiFeedback> listByGmId(String gmId);
    int updateState(Integer afId, Integer state);
}
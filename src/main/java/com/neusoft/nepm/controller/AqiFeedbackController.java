package com.neusoft.nepm.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.neusoft.nepm.dto.AfPageRequestDto;
import com.neusoft.nepm.dto.PageResponseDto;
import com.neusoft.nepm.dto.Result;
import com.neusoft.nepm.po.AqiFeedback;
import com.neusoft.nepm.service.AqiFeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/aqiFeedback")
public class AqiFeedbackController {

    @Autowired
    private AqiFeedbackService aqiFeedbackService;

    @PostMapping("/saveAqiFeedback")
    public Result<Integer> saveAqiFeedback(@RequestBody AqiFeedback feedback) {
        feedback.setState(0);
        int result = aqiFeedbackService.save(feedback);
        return result > 0 ? Result.success(result) : Result.error("保存失败");
    }

    @PostMapping("/listAqiFeedbackByTelId")
    public Result<List<AqiFeedback>> listAqiFeedbackByTelId(@RequestBody AqiFeedback feedback) {
        List<AqiFeedback> list = aqiFeedbackService.listByTelId(feedback.getTelId());
        return Result.success(list);
    }

    @PostMapping("/listAqiFeedbackPage")
    public Result<PageResponseDto<AqiFeedback>> listAqiFeedbackPage(@RequestBody AfPageRequestDto dto) {
        IPage<AqiFeedback> page = aqiFeedbackService.pageQuery(dto);
        PageResponseDto<AqiFeedback> response = new PageResponseDto<>();
        response.setTotal(page.getTotal());
        response.setPages(page.getPages());
        response.setPageNum((int) page.getCurrent());
        response.setPageSize((int) page.getSize());
        response.setList(page.getRecords());
        return Result.success(response);
    }

    @PostMapping("/getAqiFeedbackById")
    public Result<AqiFeedback> getAqiFeedbackById(@RequestBody AqiFeedback feedback) {
        AqiFeedback result = aqiFeedbackService.getById(feedback.getAfId());
        return result != null ? Result.success(result) : Result.error(404, "反馈不存在");
    }

    @PostMapping("/updateAqiFeedbackAssign")
    public Result<Integer> updateAqiFeedbackAssign(@RequestBody AqiFeedback feedback) {
        int result = aqiFeedbackService.updateAssign(feedback);
        return result > 0 ? Result.success(result) : Result.error("指派失败");
    }

    @PostMapping("/listAqiFeedbackByGmId")
    public Result<List<AqiFeedback>> listAqiFeedbackByGmId(@RequestBody AqiFeedback feedback) {
        List<AqiFeedback> list = aqiFeedbackService.listByGmId(feedback.getGmId());
        return Result.success(list);
    }

    @PostMapping("/updateAqiFeedbackState")
    public Result<Integer> updateAqiFeedbackState(@RequestBody AqiFeedback feedback) {
        int result = aqiFeedbackService.updateState(feedback.getAfId(), feedback.getState());
        return result > 0 ? Result.success(result) : Result.error("更新失败");
    }
}
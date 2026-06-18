package com.neusoft.nepm.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.neusoft.nepm.dto.AfPageRequestDto;
import com.neusoft.nepm.dto.PageResponseDto;
import com.neusoft.nepm.dto.Result;
import com.neusoft.nepm.mapper.GridCityMapper;
import com.neusoft.nepm.po.AqiFeedback;
import com.neusoft.nepm.po.GridCity;
import com.neusoft.nepm.po.GridMember;
import com.neusoft.nepm.service.AqiFeedbackService;
import com.neusoft.nepm.service.GridMemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/aqiFeedback")
public class AqiFeedbackController {

    @Autowired
    private AqiFeedbackService aqiFeedbackService;

    @Autowired
    private GridMemberService gridMemberService;

    @Autowired
    private GridCityMapper gridCityMapper;

    /**
     * 保存公众监督员反馈
     */
    /**
     * 保存公众监督员反馈
     * 接口地址：POST /aqiFeedback/saveAqiFeedback
     * 请求体：{"telId":"xxx","provinceId":1,"cityId":104,"address":"xxx","information":"xxx","estimatedGrade":3}
     */
    /**
     * 保存公众监督员反馈
     */
    @PostMapping("/saveAqiFeedback")
    public Result<Integer> saveAqiFeedback(@RequestBody AqiFeedback feedback) {
        // 参数校验
        if (feedback.getTelId() == null || feedback.getProvinceId() == null || feedback.getCityId() == null) {
            return Result.error(400, "手机号、省、市不能为空");
        }

        // 自动补全日期和时间
        if (feedback.getAfDate() == null || feedback.getAfDate().isEmpty()) {
            feedback.setAfDate(LocalDate.now().toString());
        }
        if (feedback.getAfTime() == null || feedback.getAfTime().isEmpty()) {
            feedback.setAfTime(LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
        }

        // 设置初始状态为未指派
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
    public Result<PageResponseDto<AqiFeedback>> listAqiFeedbackPage(AfPageRequestDto dto) {
        IPage<AqiFeedback> page = aqiFeedbackService.pageQuery(dto);
        PageResponseDto<AqiFeedback> response = new PageResponseDto<>();
        response.setTotal(page.getTotal());
        response.setPages(page.getPages());
        response.setPageNum((int) page.getCurrent());
        response.setPageSize((int) page.getSize());
        response.setList(page.getRecords());
        return Result.success(response);
    }

    @RequestMapping(value = "/getAqiFeedbackById", method = {RequestMethod.GET, RequestMethod.POST})
    public Result<AqiFeedback> getAqiFeedbackById(
            @RequestParam(required = false) Integer afId,
            @RequestBody(required = false) AqiFeedback feedback) {

        // 优先从 body 取，没有就从参数取
        Integer id = (feedback != null && feedback.getAfId() != null)
                ? feedback.getAfId()
                : afId;

        if (id == null) {
            return Result.error(400, "反馈编号不能为空");
        }

        AqiFeedback result = aqiFeedbackService.getById(id);
        return result != null ? Result.success(result) : Result.error(404, "反馈不存在");
    }

    /**
     * 指派网格员（兼容两种路径）
     */
    @PostMapping({"/updateAqiFeedbackAssign", "/smartAssign"})
    public Result<Integer> updateAqiFeedbackAssign(@RequestBody AqiFeedback feedback) {
        if (feedback.getAfId() == null || feedback.getGmId() == null) {
            return Result.error(400, "反馈编号和网格员编号不能为空");
        }

        // 自动补全日期和时间
        if (feedback.getAssignDate() == null) {
            feedback.setAssignDate(LocalDate.now().toString());
        }
        if (feedback.getAssignTime() == null) {
            feedback.setAssignTime(LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
        }
        if (feedback.getState() == null) {
            feedback.setState(1);
        }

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

    @GetMapping("/feedback/assignCandidates/{feedbackId}")
    public Result<Map<String, Object>> getAssignCandidates(@PathVariable Integer feedbackId) {
        AqiFeedback feedback = aqiFeedbackService.getById(feedbackId);
        if (feedback == null) {
            return Result.error(404, "反馈不存在");
        }

        // 1. 查询本地网格员（本省本市）
        List<GridMember> localMembers = gridMemberService.listByProvinceAndCity(
                feedback.getProvinceId(),
                feedback.getCityId(),
                0
        );
        localMembers.forEach(m -> m.setPassword(null));

        // 2. 查询外省网格员（本省其他市 + 其他省份）
        List<GridMember> remoteMembers = gridMemberService.listRemoteMembers(
                feedback.getProvinceId(),
                feedback.getCityId(),
                0
        );
        remoteMembers.forEach(m -> m.setPassword(null));

        // 3. 获取城市名称
        String cityName = "";
        GridCity city = gridCityMapper.selectById(feedback.getCityId());
        if (city != null) {
            cityName = city.getCityName();
        }

        Map<String, Object> result = new HashMap<>();
        result.put("hasLocal", !localMembers.isEmpty());
        result.put("localMembers", localMembers);
        result.put("remoteMembers", remoteMembers);
        result.put("cityName", cityName);

        return Result.success(result);
    }
}
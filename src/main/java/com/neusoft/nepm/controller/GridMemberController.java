package com.neusoft.nepm.controller;

import com.neusoft.nepm.dto.Result;
import com.neusoft.nepm.po.GridMember;
import com.neusoft.nepm.service.GridMemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/gridMember")
public class GridMemberController {

    @Autowired
    private GridMemberService gridMemberService;

    @PostMapping("/listGridMemberByProvinceId")
    public Result<List<GridMember>> listGridMemberByProvinceId(@RequestBody GridMember gridMember) {
        List<GridMember> list = gridMemberService.listByProvinceAndCity(
                gridMember.getProvinceId(),
                gridMember.getCityId(),
                null
        );
        list.forEach(m -> m.setPassword(null));
        return Result.success(list);
    }

    @PostMapping("/getGridMemberByCodeByPass")
    public Result<GridMember> getGridMemberByCodeByPass(@RequestBody GridMember gridMember) {
        GridMember result = gridMemberService.login(gridMember.getGmCode(), gridMember.getPassword());
        if (result != null) {
            result.setPassword("******");
            return Result.success(result);
        }
        return Result.error(401, "网格员编码或密码错误");
    }
}
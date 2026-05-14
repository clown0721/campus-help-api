package com.campus.help.controller;

import com.campus.help.common.Result;
import com.campus.help.entity.SkillType;
import com.campus.help.service.SkillTypeService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/skillType")
@CrossOrigin
public class SkillTypeController {
    @Resource
    private SkillTypeService skillTypeService;

    @GetMapping("/list")
    public Result<List<SkillType>> list() {
        return Result.success(skillTypeService.list());
    }
}
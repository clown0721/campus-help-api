package com.campus.help.controller;

import com.campus.help.common.Result;
import com.campus.help.entity.Skill;
import com.campus.help.service.SkillService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/skill")
@CrossOrigin
public class SkillController {

    @Resource
    private SkillService skillService;

    // 用户发布技能（提交代审核）
    @PostMapping("/publish")
    public Result<Boolean> publish(@RequestBody Skill skill) {
        // 校验必填字段
        if (skill.getTitle() == null || skill.getDescription() == null || skill.getTypeId() == null) {
            return Result.fail("信息不完整，请补全后再提交");
        }
        // 提交时状态设为【待审核】
        skill.setStatus(0);
        skill.setCreateTime(LocalDateTime.now());
        boolean save = skillService.save(skill);
        return save ? Result.success(true) : Result.fail("提交失败");
    }

    // 管理员审核技能
    @PostMapping("/audit")
    public Result<Boolean> audit(@RequestBody Skill skill) {
        Skill exist = skillService.getById(skill.getSkillId());
        if (exist == null) {
            return Result.fail("技能不存在");
        }
        exist.setStatus(skill.getStatus());
        boolean update = skillService.updateById(exist);
        return update ? Result.success(true) : Result.fail("审核失败");
    }

    // 用户查看自己的技能（含待审核/驳回/已发布）
    @GetMapping("/my/{userId}")
    public Result<List<Skill>> mySkills(@PathVariable Long userId) {
        return Result.success(skillService.lambdaQuery()
                .eq(Skill::getUserId, userId)
                .list());
    }

    // 大厅只显示已通过审核的技能
    @GetMapping("/list")
    public Result<List<Skill>> list() {
        return Result.success(skillService.lambdaQuery()
                .eq(Skill::getStatus, 1)
                .list());
    }
    @GetMapping("/detail/{id}")
    public Result<Skill> getDetail(@PathVariable Long id) {
        Skill skill = skillService.getById(id);
        if (skill == null) {
            return Result.fail("技能不存在");
        }
        return Result.success(skill);
    }
}
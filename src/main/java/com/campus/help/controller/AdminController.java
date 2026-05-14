package com.campus.help.controller;

import com.campus.help.common.Result;
import com.campus.help.entity.Admin;
import com.campus.help.entity.Skill;
import com.campus.help.service.AdminService;
import com.campus.help.service.SkillService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@CrossOrigin
public class AdminController {

    @Resource
    private AdminService adminService;

    @Resource
    private SkillService skillService;


    @PostMapping("/login")
    public Result<Admin> login(@RequestBody Admin admin) {
        Admin loginAdmin = adminService.login(admin.getUsername(), admin.getPassword());
        if (loginAdmin == null) {
            return Result.fail("账号或密码错误");
        }
        return Result.success(loginAdmin);
    }

    // 待审核技能列表
    @GetMapping("/skill/pending")
    public Result<List<Skill>> getPendingSkills() {
        return Result.success(skillService.lambdaQuery()
                .eq(Skill::getStatus, 0)
                .list());
    }

    // 审核：1=通过 2=驳回
    @PostMapping("/skill/audit")
    public Result<Boolean> auditSkill(@RequestBody Skill skill) {
        Skill exist = skillService.getById(skill.getSkillId());
        exist.setStatus(skill.getStatus());
        return Result.success(skillService.updateById(exist));
    }
}
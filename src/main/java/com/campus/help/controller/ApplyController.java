package com.campus.help.controller;

import com.campus.help.common.Result;
import com.campus.help.entity.Apply;
import com.campus.help.service.ApplyService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import com.campus.help.service.SkillService;

import java.util.List;

@RestController
@RequestMapping("/apply")
@CrossOrigin
public class ApplyController {

    @Resource
    private ApplyService applyService;
    @Resource
    private SkillService skillService;

    // 提交接单申请
    @PostMapping("/submit")
    public Result<Boolean> submit(@RequestBody Apply apply) {
        apply.setStatus(0);

        apply.setPublisherId(skillService.getById(apply.getSkillId()).getUserId());
        boolean save = applyService.save(apply);
        return Result.success(save);
    }
    @PostMapping("/finish")
    public Result<Boolean> finishApply(@RequestBody Apply apply) {
        boolean update = applyService.lambdaUpdate()
                .set(Apply::getStatus, 2) // 2 = 已完成
                .eq(Apply::getId, apply.getId())
                .update();
        return Result.success(update);
    }
    @PostMapping("/handle")
    public Result<Boolean> handleApply(@RequestBody Apply apply) {
        // 只更新状态：1=接受，2=拒绝
        boolean update = applyService.lambdaUpdate()
                .set(Apply::getStatus, apply.getStatus())
                .eq(Apply::getId, apply.getId())
                .update();
        return Result.success(update);
    }

    @GetMapping("/my")
    public Result<List<Apply>> getMyApply(@RequestParam Long userId) {

        return Result.<List<Apply>>success(applyService.getMyApply(userId));
    }
    @GetMapping("/publish")
    public Result<List<Apply>> getMyPublishApply(@RequestParam Long userId) {
        return Result.success(applyService.getMyPublishApply(userId));
    }

}
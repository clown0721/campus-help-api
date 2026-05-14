package com.campus.help.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.campus.help.common.Result;
import com.campus.help.entity.Skill;
import com.campus.help.entity.User;
import com.campus.help.service.SkillService;
import com.campus.help.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@CrossOrigin // 必须保留
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private SkillService skillService;

    @PostMapping("/login")
    public Result login(@RequestBody User user) {
        User loginUser = userService.login(user);
        if (loginUser == null) {
            return Result.fail("账号或密码错误");
        }
        return Result.success(loginUser);
    }

    @PostMapping("/register")
    public Result register(@RequestBody User user) {
        try {
            boolean success = userService.register(user);
            if (success) {
                return Result.success("注册成功");
            } else {
                return Result.fail("用户名已存在或格式错误");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return Result.fail("服务器异常：" + e.getMessage());
        }
    }
    // 分页查询所有用户（管理员）
    @GetMapping("/list")
    public Result<Page<User>> list(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String username
    ) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        if (username != null && !username.isEmpty()) {
            wrapper.like("username", username);
        }
        Page<User> page = userService.page(new Page<>(pageNum, pageSize), wrapper);
        return Result.success(page);
    }

    // 新增用户
    @PostMapping("/add")
    public Result<Boolean> add(@RequestBody User user) {
        user.setCreateTime(java.time.LocalDateTime.now());
        user.setRole(0); // 0 = 普通用户，1 = 管理员
        return Result.success(userService.save(user));
    }

    // 修改用户
    @PutMapping("/update")
    public Result<Boolean> update(@RequestBody User user) {
        return Result.success(userService.updateById(user));
    }

    // 删除用户
    @DeleteMapping("/delete/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        // 1. 先删除该用户发布的所有技能
        skillService.lambdaUpdate()
                .eq(Skill::getUserId, id)
                .remove();
        // 2. 再删除用户
        return Result.success(userService.removeById(id));
    }

    // 根据ID查询
    @GetMapping("/{id}")
    public Result<User> getById(@PathVariable Long id) {
        return Result.success(userService.getById(id));
    }

    @GetMapping("/info/{id}")
    public Result info(@PathVariable Long id) {
        User user = userService.getById(id);
        return Result.success(user);
    }
}
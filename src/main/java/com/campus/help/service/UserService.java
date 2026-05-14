package com.campus.help.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.campus.help.entity.User;

public interface UserService extends IService<User> {
    // 登录
    User login(User user);
    // 注册
    boolean register(User user);
}
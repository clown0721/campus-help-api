package com.campus.help.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.campus.help.entity.User;
import com.campus.help.mapper.UserMapper;
import com.campus.help.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public User login(User user) {
        // 条件查询：用户名+密码匹配
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, user.getUsername())
                .eq(User::getPassword, user.getPassword());
        return baseMapper.selectOne(queryWrapper);
    }

    @Override
    public boolean register(User user) {
        // 校验用户名是否已存在
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, user.getUsername());
        User existUser = baseMapper.selectOne(queryWrapper);
        if (existUser != null) {
            return false; // 用户名已存在
        }
        // 新增用户
        return save(user);
    }
}
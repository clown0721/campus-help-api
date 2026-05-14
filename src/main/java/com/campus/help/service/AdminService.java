package com.campus.help.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.campus.help.entity.Admin;

public interface AdminService extends IService<Admin> {
    Admin login(String username, String password);
}
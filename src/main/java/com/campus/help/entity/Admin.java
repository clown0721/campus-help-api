package com.campus.help.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("admin")
public class Admin {
    @TableId(type = IdType.AUTO)
    private Long adminId;      // 管理员ID
    private String username;   // 账号
    private String password;   // 密码
    private Integer role;      // 角色


}
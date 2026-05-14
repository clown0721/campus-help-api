package com.campus.help.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("user")
public class User {
    @TableId(type = IdType.AUTO)
    private Long userId;       // 主键ID
    private String username;   // 账号
    private String password;   // 密码
    private String nickname;   // 昵称
    private String phone;      // 手机号
    private Integer role;      // 角色（0普通用户/1管理员）
    private LocalDateTime createTime; // 创建时间


}
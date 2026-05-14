package com.campus.help.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

// Apply.java
@Data
@TableName("apply")
public class Apply {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long skillId;
    private Long receiverId;
    private Long publisherId;
    private Integer status;
    @TableField(exist = false)
    private Skill skill;
}


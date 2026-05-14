package com.campus.help.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("skill_type")
public class SkillType {
    @TableId(type = IdType.AUTO)
    private Long typeId;
    private String typeName;
    private String description;
}
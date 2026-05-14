package com.campus.help.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("skill")
public class Skill {
    @TableId(type = IdType.AUTO)
    private Long skillId;      // 技能ID
    private Long userId;       // 发布者用户ID
    private Long typeId;       // 技能分类ID
    private String title;      // 技能标题
    private String description;// 技能描述
    private Double price;      // 技能价格
    private Integer status;    // 技能状态（如0待审核/1已发布/2已锁定）
    private LocalDateTime createTime; // 创建时间


}
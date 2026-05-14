package com.campus.help.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("order")
public class Order {
    @TableId(type = IdType.AUTO)
    private Long orderId;      // 订单ID
    private Long skillId;      // 关联技能ID
    private Long publisherId;   // 发布者用户ID
    private Long receiverId;   // 接单人用户ID
    private Integer status;    // 订单状态（0待确认/1进行中/2已完成/3已取消）
    private LocalDateTime createTime;   // 创建时间
    private LocalDateTime completeTime; // 成时间


}
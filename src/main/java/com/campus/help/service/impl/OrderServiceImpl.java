package com.campus.help.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.campus.help.entity.Order;
import com.campus.help.entity.Skill;
import com.campus.help.mapper.OrderMapper;
import com.campus.help.service.OrderService;
import com.campus.help.service.SkillService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {

    @Resource
    private SkillService skillService;

    @Override
    public List<Order> getByPublisher(Long userId) {
        return lambdaQuery().eq(Order::getPublisherId, userId).list();
    }

    @Override
    public List<Order> getByReceiver(Long userId) {
        return lambdaQuery().eq(Order::getReceiverId, userId).list();
    }

    @Override
    public boolean handleOrder(Long orderId, Integer status) {
        Order order = getById(orderId);
        if (order == null) return false;

        order.setStatus(status);
        if (status == 2) {
            order.setCompleteTime(LocalDateTime.now());
        }

        boolean update = updateById(order);

        // 同步修改技能状态
        if (update) {
            Skill skill = skillService.getById(order.getSkillId());
            if (skill != null) {
                if (status == 1) skill.setStatus(2); // 进行中 → 锁定
                if (status == 2) skill.setStatus(1); // 已完成 → 可接单
                if (status == 3) skill.setStatus(1); // 已取消 → 可接单
                skillService.updateById(skill);
            }
        }
        return update;
    }
}
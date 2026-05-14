package com.campus.help.controller;

import com.campus.help.common.Result;
import com.campus.help.entity.Order;
import com.campus.help.service.OrderService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
@CrossOrigin
public class OrderController {

    @Resource
    private OrderService orderService;

    // 创建订单（接单）
    @PostMapping("/create")
    public Result<Boolean> create(@RequestBody Order order) {
        order.setStatus(0);
        boolean save = orderService.save(order);
        return save ? Result.success(true) : Result.fail("创建失败");
    }

    // 我发布的订单
    @GetMapping("/publisher/{userId}")
    public Result<List<Order>> publisher(@PathVariable Long userId) {
        return Result.success(orderService.getByPublisher(userId));
    }

    // 我接收的订单
    @GetMapping("/receiver/{userId}")
    public Result<List<Order>> receiver(@PathVariable Long userId) {
        return Result.success(orderService.getByReceiver(userId));
    }

    // 处理订单：确认(1)、完成(2)、取消(3)
    @PostMapping("/handle")
    public Result<Boolean> handle(@RequestBody Order order) {
        boolean b = orderService.handleOrder(order.getOrderId(), order.getStatus());
        return b ? Result.success(true) : Result.fail("操作失败");
    }
}
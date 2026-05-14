package com.campus.help.service;
import com.baomidou.mybatisplus.extension.service.IService;
import com.campus.help.entity.Order;
import java.util.List;

public interface OrderService extends IService<Order> {
    List<Order> getByPublisher(Long userId);
    List<Order> getByReceiver(Long userId);
    boolean handleOrder(Long orderId, Integer status);
}
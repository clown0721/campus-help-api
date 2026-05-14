package com.campus.help.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.campus.help.entity.Order;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OrderMapper extends BaseMapper<Order> {}
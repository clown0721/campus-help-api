package com.campus.help.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.campus.help.entity.Apply;

import java.util.List;

public interface ApplyService extends IService<Apply> {
    List<Apply> getMyApply(Long userId);
    List<Apply> getMyPublishApply(Long userId);
}
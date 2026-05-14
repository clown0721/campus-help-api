package com.campus.help.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.campus.help.entity.Skill;

import java.util.List;

public interface SkillService extends IService<Skill> {
    List<Skill> getMyList(Long userId);
}
package com.campus.help.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.campus.help.entity.SkillType;
import com.campus.help.mapper.SkillTypeMapper;
import com.campus.help.service.SkillTypeService;
import org.springframework.stereotype.Service;

@Service
public class SkillTypeServiceImpl extends ServiceImpl<SkillTypeMapper, SkillType> implements SkillTypeService {
}
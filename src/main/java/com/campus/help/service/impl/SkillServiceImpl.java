package com.campus.help.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.campus.help.entity.Skill;
import com.campus.help.mapper.SkillMapper;
import com.campus.help.service.SkillService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SkillServiceImpl extends ServiceImpl<SkillMapper, Skill> implements SkillService {
    @Override
    public List<Skill> getMyList(Long userId) {
        return lambdaQuery().eq(Skill::getUserId, userId).list();
    }
}
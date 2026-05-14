package com.campus.help.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.campus.help.entity.Apply;
import com.campus.help.entity.Skill;
import com.campus.help.mapper.ApplyMapper;
import com.campus.help.service.ApplyService;
import com.campus.help.service.SkillService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplyServiceImpl extends ServiceImpl<ApplyMapper, Apply> implements ApplyService {
    @Resource
    private SkillService skillService;
    @Override
    public List<Apply> getMyApply(Long userId) {
        List<Apply> list = lambdaQuery()
                .eq(Apply::getReceiverId, userId)
                .list();

        // 给每个申请，强制注入技能信息
        list.forEach(apply -> {
            // 从数据库中查询技能信息
            Skill skill = skillService.getById(apply.getSkillId());
            // 关键：必须调用 setSkill 方法，才能把技能信息存进 Apply 对象里
            apply.setSkill(skill);
        });

        return list;
    }
    public List<Apply> getMyPublishApply(Long userId) {
        return lambdaQuery()
                .eq(Apply::getPublisherId, userId)
                .list();
    }

}
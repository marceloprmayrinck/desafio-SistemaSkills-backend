package com.sistemaskill.service;

import com.sistemaskill.dto.SkillDisponivelResponse;
import com.sistemaskill.repository.SkillRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SkillService {

    private final SkillRepository skillRepository;

    public SkillService(SkillRepository skillRepository) {
        this.skillRepository = skillRepository;
    }

    public List<SkillDisponivelResponse> listarDisponiveis() {
        return skillRepository.findAll().stream()
                .map(skill -> new SkillDisponivelResponse(
                        skill.getId(),
                        skill.getNome(),
                        skill.getImagemUrl()
                ))
                .toList();
    }
}

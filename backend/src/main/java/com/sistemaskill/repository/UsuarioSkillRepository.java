package com.sistemaskill.repository;

import com.sistemaskill.entity.UsuarioSkill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UsuarioSkillRepository extends JpaRepository<UsuarioSkill, Long> {

    List<UsuarioSkill> findByUsuarioId(Long usuarioId);

    Optional<UsuarioSkill> findByUsuarioIdAndSkillId(Long usuarioId, Long skillId);
}

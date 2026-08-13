package com.sistemaskill.service;

import com.sistemaskill.dto.AssociarSkillRequest;
import com.sistemaskill.dto.AtualizarLevelRequest;
import com.sistemaskill.dto.UsuarioSkillResponse;
import com.sistemaskill.entity.Skill;
import com.sistemaskill.entity.Usuario;
import com.sistemaskill.entity.UsuarioSkill;
import com.sistemaskill.exception.AcessoNegadoException;
import com.sistemaskill.exception.RecursoNaoEncontradoException;
import com.sistemaskill.exception.SkillJaAssociadaException;
import com.sistemaskill.repository.SkillRepository;
import com.sistemaskill.repository.UsuarioRepository;
import com.sistemaskill.repository.UsuarioSkillRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UsuarioSkillService {

    private final UsuarioSkillRepository usuarioSkillRepository;
    private final UsuarioRepository usuarioRepository;
    private final SkillRepository skillRepository;

    public UsuarioSkillService(
            UsuarioSkillRepository usuarioSkillRepository,
            UsuarioRepository usuarioRepository,
            SkillRepository skillRepository
    ) {
        this.usuarioSkillRepository = usuarioSkillRepository;
        this.usuarioRepository = usuarioRepository;
        this.skillRepository = skillRepository;
    }

    public List<UsuarioSkillResponse> listarPorUsuario(Long usuarioId, Long usuarioIdAutenticado) {
        validarDono(usuarioId, usuarioIdAutenticado);

        return usuarioSkillRepository.findByUsuarioId(usuarioId).stream()
                .map(this::paraResponse)
                .toList();
    }

    public UsuarioSkillResponse associar(Long usuarioId, Long usuarioIdAutenticado, AssociarSkillRequest request) {
        validarDono(usuarioId, usuarioIdAutenticado);

        usuarioSkillRepository.findByUsuarioIdAndSkillId(usuarioId, request.skillId())
                .ifPresent(us -> {
                    throw new SkillJaAssociadaException();
                });

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));

        Skill skill = skillRepository.findById(request.skillId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Skill não encontrada"));

        UsuarioSkill novaAssociacao = UsuarioSkill.builder()
                .usuario(usuario)
                .skill(skill)
                .level(request.level())
                .build();

        UsuarioSkill salvo = usuarioSkillRepository.save(novaAssociacao);

        return paraResponse(salvo);
    }

    public UsuarioSkillResponse atualizarLevel(Long id, Long usuarioIdAutenticado, AtualizarLevelRequest request) {
        UsuarioSkill usuarioSkill = buscarEValidarDono(id, usuarioIdAutenticado);

        usuarioSkill.setLevel(request.level());
        UsuarioSkill atualizado = usuarioSkillRepository.save(usuarioSkill);

        return paraResponse(atualizado);
    }

    public void excluir(Long id, Long usuarioIdAutenticado) {
        UsuarioSkill usuarioSkill = buscarEValidarDono(id, usuarioIdAutenticado);
        usuarioSkillRepository.delete(usuarioSkill);
    }



    private UsuarioSkill buscarEValidarDono(Long id, Long usuarioIdAutenticado) {
        UsuarioSkill usuarioSkill = usuarioSkillRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Associação de skill não encontrada"));

        if (!usuarioSkill.getUsuario().getId().equals(usuarioIdAutenticado)) {
            throw new AcessoNegadoException();
        }

        return usuarioSkill;
    }


    private void validarDono(Long usuarioIdDaUrl, Long usuarioIdAutenticado) {
        if (!usuarioIdDaUrl.equals(usuarioIdAutenticado)) {
            throw new AcessoNegadoException();
        }
    }

    private UsuarioSkillResponse paraResponse(UsuarioSkill usuarioSkill) {
        return new UsuarioSkillResponse(
                usuarioSkill.getId(),
                usuarioSkill.getSkill().getId(),
                usuarioSkill.getSkill().getNome(),
                usuarioSkill.getSkill().getDescricao(),
                usuarioSkill.getSkill().getImagemUrl(),
                usuarioSkill.getLevel()
        );
    }
}
package com.sistemaskill.controller;

import com.sistemaskill.dto.AssociarSkillRequest;
import com.sistemaskill.dto.AtualizarLevelRequest;
import com.sistemaskill.dto.UsuarioSkillResponse;
import com.sistemaskill.security.UsuarioAutenticado;
import com.sistemaskill.service.UsuarioSkillService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UsuarioSkillController {

    private final UsuarioSkillService usuarioSkillService;

    public UsuarioSkillController(UsuarioSkillService usuarioSkillService) {
        this.usuarioSkillService = usuarioSkillService;
    }

    @GetMapping("/api/usuarios/{usuarioId}/skills")
    public ResponseEntity<List<UsuarioSkillResponse>> listar(
            @PathVariable Long usuarioId,
            @AuthenticationPrincipal UsuarioAutenticado usuarioAutenticado
    ) {
        var resposta = usuarioSkillService.listarPorUsuario(usuarioId, usuarioAutenticado.id());
        return ResponseEntity.ok(resposta);
    }

    @PostMapping("/api/usuarios/{usuarioId}/skills")
    public ResponseEntity<UsuarioSkillResponse> associar(
            @PathVariable Long usuarioId,
            @Valid @RequestBody AssociarSkillRequest request,
            @AuthenticationPrincipal UsuarioAutenticado usuarioAutenticado
    ) {
        var resposta = usuarioSkillService.associar(usuarioId, usuarioAutenticado.id(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(resposta);
    }

    @PutMapping("/api/usuario-skills/{id}")
    public ResponseEntity<UsuarioSkillResponse> atualizarLevel(
            @PathVariable Long id,
            @Valid @RequestBody AtualizarLevelRequest request,
            @AuthenticationPrincipal UsuarioAutenticado usuarioAutenticado
    ) {
        var resposta = usuarioSkillService.atualizarLevel(id, usuarioAutenticado.id(), request);
        return ResponseEntity.ok(resposta);
    }

    @DeleteMapping("/api/usuario-skills/{id}")
    public ResponseEntity<Void> excluir(
            @PathVariable Long id,
            @AuthenticationPrincipal UsuarioAutenticado usuarioAutenticado
    ) {
        usuarioSkillService.excluir(id, usuarioAutenticado.id());
        return ResponseEntity.noContent().build();
    }
}

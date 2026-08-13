package com.sistemaskill.service;

import com.sistemaskill.dto.CadastroRequest;
import com.sistemaskill.dto.CadastroResponse;
import com.sistemaskill.dto.LoginRequest;
import com.sistemaskill.dto.LoginResponse;
import com.sistemaskill.entity.Usuario;
import com.sistemaskill.exception.CredenciaisInvalidasException;
import com.sistemaskill.exception.LoginJaCadastradoException;
import com.sistemaskill.repository.UsuarioRepository;
import com.sistemaskill.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService
    ) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public LoginResponse login(LoginRequest request) {
        Usuario usuario = usuarioRepository.findByLogin(request.login())
                .orElseThrow(CredenciaisInvalidasException::new);

        if (!passwordEncoder.matches(request.senha(), usuario.getSenha())) {
            throw new CredenciaisInvalidasException();
        }

        String token = jwtService.gerarToken(usuario.getId(), usuario.getLogin());

        return new LoginResponse(token, usuario.getId(), usuario.getLogin(), usuario.getNomeUsuario());
    }

    public CadastroResponse cadastrar(CadastroRequest request) {
        if (usuarioRepository.existsByLogin(request.login())) {
            throw new LoginJaCadastradoException();
        }

        Usuario usuario = Usuario.builder()
                .login(request.login())
                .senha(passwordEncoder.encode(request.senha()))
                .nomeUsuario(request.nomeUsuario())
                .build();

        Usuario salvo = usuarioRepository.save(usuario);

        return new CadastroResponse(salvo.getId(), salvo.getLogin(), salvo.getNomeUsuario());
    }
}

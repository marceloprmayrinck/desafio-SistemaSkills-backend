package com.sistemaskill.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "usuario_skill")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioSkill {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_usuario_skill")
    @SequenceGenerator(name = "seq_usuario_skill", sequenceName = "seq_usuario_skill", allocationSize = 1)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "skill_id", nullable = false)
    private Skill skill;

    @Column(nullable = false, length = 50)
    private String level;

    @Column(name = "data_associacao", nullable = false, updatable = false)
    private LocalDateTime dataAssociacao;

    @PrePersist
    protected void aoPersistir() {
        this.dataAssociacao = LocalDateTime.now();
    }
}

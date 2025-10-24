package com.example.manutencao.manutencao_computadores.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne private Client cliente;
    @ManyToOne private Collaborator colaborador;
    private String descritivo;

    @Enumerated(EnumType.STRING)
    private Situation situacao = Situation.SEM_ALOCACAO;

    private LocalDate dataAbertura;
    private LocalDate dataEncerramento;
}
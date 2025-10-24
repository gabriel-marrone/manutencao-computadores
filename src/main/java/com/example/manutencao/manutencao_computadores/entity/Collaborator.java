package com.example.manutencao.manutencao_computadores.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Collaborator {
    @Id
    private String cpf;
    private String cargo;

    @OneToOne
    @MapsId
    @JoinColumn(name = "cpf")
    private Person pessoa;
}
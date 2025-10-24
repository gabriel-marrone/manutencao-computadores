package com.example.manutencao.manutencao_computadores.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Client {
    @Id
    private String cpf;

    @OneToOne
    @MapsId
    @JoinColumn(name = "cpf")
    private Person pessoa;
}
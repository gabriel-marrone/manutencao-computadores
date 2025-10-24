package com.example.manutencao.manutencao_computadores.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Person {
    @Id
    private String cpf;
    private String nome;
    private String email;

    @ManyToOne
    @JoinColumn(name = "address_id")
    private Address endereco;
}
package com.example.manutencao.manutencao_computadores.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.manutencao.manutencao_computadores.entity.Person;

public interface PersonRepository extends JpaRepository<Person, String> {}

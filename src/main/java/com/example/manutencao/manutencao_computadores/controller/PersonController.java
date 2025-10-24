package com.example.manutencao.manutencao_computadores.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;

import com.example.manutencao.manutencao_computadores.entity.Person;
import com.example.manutencao.manutencao_computadores.service.PersonService;

@RestController
@RequestMapping("/persons")
@RequiredArgsConstructor
public class PersonController {
    private final PersonService service;

    @PostMapping
    public ResponseEntity<Person> salvar(@RequestBody Person p) {
        return ResponseEntity.ok(service.salvar(p));
    }

    @GetMapping
    public ResponseEntity<List<Person>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @DeleteMapping("/{cpf}")
    public ResponseEntity<Void> deletar(@PathVariable String cpf) {
        service.deletar(cpf);
        return ResponseEntity.noContent().build();
    }
}
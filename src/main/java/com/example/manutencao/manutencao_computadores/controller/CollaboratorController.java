package com.example.manutencao.manutencao_computadores.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;

import com.example.manutencao.manutencao_computadores.entity.Collaborator;
import com.example.manutencao.manutencao_computadores.service.CollaboratorService;

@RestController
@RequestMapping("/collaborators")
@RequiredArgsConstructor
public class CollaboratorController {
    private final CollaboratorService service;

    @PostMapping
    public ResponseEntity<Collaborator> salvar(@RequestBody Collaborator c) {
        return ResponseEntity.ok(service.salvar(c));
    }

    @GetMapping
    public ResponseEntity<List<Collaborator>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @DeleteMapping("/{cpf}")
    public ResponseEntity<Void> deletar(@PathVariable String cpf) {
        service.deletar(cpf);
        return ResponseEntity.noContent().build();
    }
}
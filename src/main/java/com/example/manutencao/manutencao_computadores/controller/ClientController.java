package com.example.manutencao.manutencao_computadores.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;

import com.example.manutencao.manutencao_computadores.entity.Client;
import com.example.manutencao.manutencao_computadores.service.ClientService;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {
    private final ClientService service;

    @PostMapping
    public ResponseEntity<Client> salvar(@RequestBody Client c) {
        return ResponseEntity.ok(service.salvar(c));
    }

    @GetMapping
    public ResponseEntity<List<Client>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @DeleteMapping("/{cpf}")
    public ResponseEntity<Void> deletar(@PathVariable String cpf) {
        service.deletar(cpf);
        return ResponseEntity.noContent().build();
    }
}
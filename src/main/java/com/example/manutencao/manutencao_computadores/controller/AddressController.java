package com.example.manutencao.manutencao_computadores.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;

import com.example.manutencao.manutencao_computadores.entity.Address;
import com.example.manutencao.manutencao_computadores.service.AddressService;

@RestController
@RequestMapping("/addresses")
@RequiredArgsConstructor
public class AddressController {
    private final AddressService service;

    @PostMapping
    public ResponseEntity<Address> salvar(@RequestBody Address a) {
        return ResponseEntity.ok(service.salvar(a));
    }

    @GetMapping
    public ResponseEntity<List<Address>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
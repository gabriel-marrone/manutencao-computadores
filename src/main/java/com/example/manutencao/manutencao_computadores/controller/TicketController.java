package com.example.manutencao.manutencao_computadores.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;

import com.example.manutencao.manutencao_computadores.entity.Ticket;
import com.example.manutencao.manutencao_computadores.service.TicketService;

@RestController
@RequestMapping("/tickets")
@RequiredArgsConstructor
public class TicketController {
    private final TicketService service;

    public static class CreateTicketDTO {
        public String clienteCpf;
        public String descritivo;
    }

    public static class AllocateDTO {
        public String colaboradorCpf;
    }

    @PostMapping
    public ResponseEntity<Ticket> criar(@RequestBody CreateTicketDTO dto) {
        Ticket t = service.criar(dto.clienteCpf, dto.descritivo);
        return ResponseEntity.status(HttpStatus.CREATED).body(t);
    }

    @PutMapping("/{id}/alocar")
    public ResponseEntity<Ticket> alocar(@PathVariable Integer id, @RequestBody AllocateDTO dto) {
        return ResponseEntity.ok(service.alocar(id, dto.colaboradorCpf));
    }

    @PutMapping("/{id}/encerrar")
    public ResponseEntity<Ticket> encerrar(@PathVariable Integer id) {
        return ResponseEntity.ok(service.encerrar(id));
    }

    @GetMapping
    public ResponseEntity<List<Ticket>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
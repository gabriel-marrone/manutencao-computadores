package com.example.manutencao.manutencao_computadores.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.time.LocalDate;
import java.util.List;
import com.example.manutencao.manutencao_computadores.entity.*;
import com.example.manutencao.manutencao_computadores.repository.*;

@Service
@RequiredArgsConstructor
public class TicketService {
    private final TicketRepository ticketRepo;
    private final ClientRepository clienteRepo;
    private final CollaboratorRepository colaboradorRepo;

    public Ticket criar(String clienteCpf, String descritivo) {
        Client cliente = clienteRepo.findById(clienteCpf).orElseThrow();
        Ticket t = new Ticket();
        t.setCliente(cliente);
        t.setDescritivo(descritivo);
        t.setSituacao(Situation.SEM_ALOCACAO);
        t.setDataAbertura(LocalDate.now());
        return ticketRepo.save(t);
    }

    public Ticket alocar(Integer id, String colaboradorCpf) {
        Ticket t = ticketRepo.findById(id).orElseThrow();
        Collaborator c = colaboradorRepo.findById(colaboradorCpf).orElseThrow();
        t.setColaborador(c);
        t.setSituacao(Situation.EM_ESPERA);
        return ticketRepo.save(t);
    }

    public Ticket encerrar(Integer id) {
        Ticket t = ticketRepo.findById(id).orElseThrow();
        t.setSituacao(Situation.ATENDIDO);
        t.setDataEncerramento(LocalDate.now());
        return ticketRepo.save(t);
    }

    public List<Ticket> listar() { return ticketRepo.findAll(); }
    public void deletar(Integer id) { ticketRepo.deleteById(id); }
}

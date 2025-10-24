package com.example.manutencao.manutencao_computadores.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.util.List;
import com.example.manutencao.manutencao_computadores.entity.Client;
import com.example.manutencao.manutencao_computadores.repository.ClientRepository;

@Service
@RequiredArgsConstructor
public class ClientService {
    private final ClientRepository repo;
    public Client salvar(Client c) { return repo.save(c); }
    public List<Client> listar() { return repo.findAll(); }
    public void deletar(String cpf) { repo.deleteById(cpf); }
}
package com.example.manutencao.manutencao_computadores.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.util.List;
import com.example.manutencao.manutencao_computadores.entity.Collaborator;
import com.example.manutencao.manutencao_computadores.repository.CollaboratorRepository;

@Service
@RequiredArgsConstructor
public class CollaboratorService {
    private final CollaboratorRepository repo;
    public Collaborator salvar(Collaborator c) { return repo.save(c); }
    public List<Collaborator> listar() { return repo.findAll(); }
    public void deletar(String cpf) { repo.deleteById(cpf); }
}
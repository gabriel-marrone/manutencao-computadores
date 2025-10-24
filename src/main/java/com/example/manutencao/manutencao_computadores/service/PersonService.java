package com.example.manutencao.manutencao_computadores.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.util.List;
import com.example.manutencao.manutencao_computadores.entity.Person;
import com.example.manutencao.manutencao_computadores.repository.PersonRepository;

@Service
@RequiredArgsConstructor
public class PersonService {
    private final PersonRepository repo;
    public Person salvar(Person p) { return repo.save(p); }
    public List<Person> listar() { return repo.findAll(); }
    public void deletar(String cpf) { repo.deleteById(cpf); }
}
package com.example.manutencao.manutencao_computadores.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.util.List;
import com.example.manutencao.manutencao_computadores.entity.Address;
import com.example.manutencao.manutencao_computadores.repository.AddressRepository;

@Service
@RequiredArgsConstructor
public class AddressService {
    private final AddressRepository repo;
    public Address salvar(Address e) { return repo.save(e); }
    public List<Address> listar() { return repo.findAll(); }
    public void deletar(Integer id) { repo.deleteById(id); }
}
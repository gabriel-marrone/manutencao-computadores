package com.example.manutencao.manutencao_computadores.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.manutencao.manutencao_computadores.entity.Address;

public interface AddressRepository extends JpaRepository<Address, Integer> {
    
}
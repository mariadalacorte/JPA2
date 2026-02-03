package com.projetoJPA.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoJPA.entity.Cliente;

public interface ClienteRepository extends JpaRepository <Cliente, Long> {
}

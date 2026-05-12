package dev.objrodrigues.baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.objrodrigues.baozistore.model.Cliente;
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    
}
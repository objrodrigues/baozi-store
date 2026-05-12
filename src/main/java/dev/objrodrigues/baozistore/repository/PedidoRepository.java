package dev.objrodrigues.baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.objrodrigues.baozistore.model.Pedido;
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    
}
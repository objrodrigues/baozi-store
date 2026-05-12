package dev.objrodrigues.baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.objrodrigues.baozistore.model.Produto;
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}
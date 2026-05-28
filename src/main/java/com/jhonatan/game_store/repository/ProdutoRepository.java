package com.jhonatan.game_store.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jhonatan.game_store.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
	
	public List<Produto> findAllByPrecoGreaterThan(Double preco);
}

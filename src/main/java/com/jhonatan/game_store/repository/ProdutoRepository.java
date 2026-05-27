package com.jhonatan.game_store.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jhonatan.game_store.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
	
	//Criação de ao menos uma Query Method
	public List<Produto> findAllByCategoriaNomeCategoriaContainingIgnoreCase(String nomeCategoria);
}

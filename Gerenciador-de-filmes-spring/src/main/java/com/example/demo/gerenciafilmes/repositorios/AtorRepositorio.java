package com.example.demo.gerenciafilmes.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entidade.ator;

@Repository
public interface AtorRepositorio extends JpaRepository<ator, Long> {

	public List<ator> findByOrderByNomeAsc();
	public ator getReferenceByNome(String nome);
}

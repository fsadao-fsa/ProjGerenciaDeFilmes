package com.example.demo.gerenciafilmes.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.demo.entidade.Diretor;
import com.example.demo.entidade.Filme;

@Repository
public interface FilmeRepositorio extends JpaRepository<Filme, Long> {

	public List<Filme> findByOrderByNomeAsc();
	public List<Filme> findByDiretorOrderByNomeAsc(Diretor diretor);
	public List<Filme> findByNotaGreaterThanEqualOrderByNome(float Nota);
	@Query(value = "SELECT * FROM cf-filme as u inner join cf-filme_elenco as e on e.filme_id=u.id WHERE elenco_id=:id order by nome", nativeQuery = true)
	public List<Filme> findByAtorOrderByNome(Long id);
	
}

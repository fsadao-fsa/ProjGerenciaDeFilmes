package com.example.demo.gerenciadorDeFilmes.servicos;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.entidade.Diretor;
import com.example.demo.entidade.Filme;
import com.example.demo.entidade.ator;
import com.example.demo.gerenciadorDeFilmes.dtos.AtorDto;
import com.example.demo.gerenciadorDeFilmes.dtos.DiretorDto;
import com.example.demo.gerenciadorDeFilmes.dtos.FilmeDto;
import com.example.demo.gerenciafilmes.repositorios.AtorRepositorio;
import com.example.demo.gerenciafilmes.repositorios.DiretorRepositorio;
import com.example.demo.gerenciafilmes.repositorios.FilmeRepositorio;

@Service
public class FilmeServico {

	@Autowired
	private FilmeRepositorio fr;
	@Autowired
	private AtorRepositorio ar;
	@Autowired
	private DiretorRepositorio dr;
	
	@Transactional(readOnly = false)
	public boolean addFilme(FilmeDto filme) {
		
		Diretor diretorJaExiste = dr.getReferenceByNome(filme.getDiretor().getNome());
		
		HashSet<ator> elenco = new HashSet<ator>();
		
		for(AtorDto a : filme.getElenco()) {
			
			ator atorJaExiste = ar.getReferenceByNome(a.getNome());
			if(atorJaExiste != null)
				elenco.add(atorJaExiste);
			else
				elenco.add(new ator(a));
		}
		
		Filme f;
		
		if(diretorJaExiste != null)
			f = new Filme(filme.getNome(), diretorJaExiste, elenco, filme.getNota());
		else
			f = new Filme(filme.getNome(), new Diretor(filme.getDiretor()), elenco, filme.getNota());
		
		Filme filmeRetorno = fr.save(f);
		
		if(filmeRetorno != null)
			return true;
		else
			return false;
	}
	
	public List<FilmeDto> listarFilmeOrdenadoPorNome() {
		
		List<Filme> filmesDoBanco = this.fr.findByOrderByNomeAsc();
		
		List<FilmeDto> filmesDto = converteListaFilmeParaFilmeDto(filmesDoBanco);
		return filmesDto;
		
	}
	
	@Transactional(readOnly = true)
	public List<FilmeDto> listaFilmesPorDiretor(DiretorDto diretor) {
		Diretor diretorDoBanco = dr.getReferenceByNome(diretor.getNome());
		
		if(diretorDoBanco == null)
			return null;
		
		List<Filme> filmesDoBanco = fr.findByDiretorOrderByNomeAsc(diretorDoBanco);
		
		List<FilmeDto> filmesDto = converteListaFilmeParaFilmeDto(filmesDoBanco);
		return filmesDto;

	}
	
	@Transactional(readOnly = true)
	public List<FilmeDto> listaFilmePorAutor(AtorDto ator) {
		ator a = this.ar.getReferenceByNome(ator.getNome());
		
		if(a == null)
			return null;
		
		List<Filme> filmesDoBanco = fr.findByAtorOrderByNome(a.getId());
		List<FilmeDto> filmesDto = converteListaFilmeParaFilmeDto(filmesDoBanco);
		
		return filmesDto;
	}

	private List<FilmeDto> converteListaFilmeParaFilmeDto(List<Filme> filmes) {
		List<FilmeDto> filmesDto = null;
		
		if(filmes != null) {
			filmesDto = new ArrayList<FilmeDto>();
			
			for(Filme f : filmes)
				filmesDto.add(new FilmeDto(f));
		}
		return filmesDto;
	}
	
	@Transactional(readOnly = true)
	public List<FilmeDto> listaFilmesPorNota(Float nota){
		
		List<Filme> filmesDoBanco = fr.findByNotaGreaterThanEqualOrderByNome(nota);
		
		List<FilmeDto> filmesDto = converteListaFilmeParaFilmeDto(filmesDoBanco);
		
		return filmesDto;
	}

}
	
	

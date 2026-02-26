package com.example.demo.gerenciadorDeFilmes.servicos;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entidade.ator;
import com.example.demo.gerenciadorDeFilmes.dtos.AtorDto;
import com.example.demo.gerenciafilmes.repositorios.AtorRepositorio;
@Service
public class AtorServico {

	/*@Autowired, com isso estou dizendo pro spring que ele vai buscar este repositório la no contexto dele de repositórios */
	@Autowired
	private AtorRepositorio ar;
	
	@org.springframework.transaction.annotation.Transactional(readOnly = false)
	public boolean addAtor(AtorDto ator) {
		ator novoAtor = new ator(ator);
			
		ator atorSalvo = this.ar.save(novoAtor);
	
		if(atorSalvo != null) {
			return true;
		} 
		else {
			return false;
		}
	}
	
	@org.springframework.transaction.annotation.Transactional(readOnly = true)
	public List<AtorDto> listaAtores() {
		
//		Esta linha vai retornar todos os atores do BD ordenado pelo nome 
		List<ator> atoresDoBanco = ar.findByOrderByNomeAsc();
		
		//faço uma lista de atores, que é o cara que vai fazer subir para outra camada de controle
		List<AtorDto> atores = null;
		
		//verifica se de fato veio algo do BD, caso sim, crio a lista com os atores retornado. Não tratei se vier null do BD
		if(atoresDoBanco != null) {
			atores = new ArrayList<AtorDto>();
			for(ator a : atoresDoBanco) {
				atores.add(new AtorDto(a));
			}
		}
		
		return atores;
	}
	
	
}

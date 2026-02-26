package com.example.demo.gerenciadorDeFilmes.servicos;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.entidade.Diretor;
import com.example.demo.gerenciadorDeFilmes.dtos.DiretorDto;
import com.example.demo.gerenciafilmes.repositorios.DiretorRepositorio;

@Service
public class DiretorServico {

	/*@Autowired, com isso estou dizendo pro spring que ele vai buscar este repositório la no contexto dele de repositórios */
	@Autowired
	private DiretorRepositorio dr;
	
	@Transactional(readOnly = false)
	public boolean addDiretor(DiretorDto diretor) {
		
		Diretor novoDiretor = dr.save(new Diretor(diretor));
			
		if(novoDiretor != null) {
			return true;
		} 
		else {
			return false;
		}
	}
	
	@Transactional(readOnly = true)
	public List<DiretorDto> listaDiretores() {
		
//		Esta linha vai retornar todos os Diretores do BD ordenado pelo nome 
		List<Diretor> diretoresDoBanco = this.dr.findByOrderByNomeAsc();
		
		//faço uma lista de Diretores, que é o cara que vai fazer subir para outra camada de controle
		List<DiretorDto> diretoresDto = null;
		
		//verifica se de fato veio algo do BD, caso sim, crio a lista com os Diretores retornado. Não tratei se vier null do BD
		if(diretoresDoBanco != null) {
			diretoresDto = new ArrayList<DiretorDto>();
			for(Diretor d : diretoresDoBanco) {
				diretoresDto.add(new DiretorDto(d));
			}
		}
		
		return diretoresDto;
	}
	
	
}
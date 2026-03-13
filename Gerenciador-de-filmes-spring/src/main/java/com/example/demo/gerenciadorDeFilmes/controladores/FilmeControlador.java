package com.example.demo.gerenciadorDeFilmes.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.gerenciadorDeFilmes.dtos.AtorDto;
import com.example.demo.gerenciadorDeFilmes.dtos.DiretorDto;
import com.example.demo.gerenciadorDeFilmes.dtos.FilmeDto;
import com.example.demo.gerenciadorDeFilmes.servicos.FilmeServico;

/*@CrossOrigin ele faz com que o backend passe a escutar a requisição de outra aplicação, como a nossa em react.
Se retirar a aplicação react, frontend não recupera nada.
*/
@CrossOrigin
@RestController
public class FilmeControlador {

	@Autowired
	private FilmeServico fs;
	
	//primeira coisa fazer. Existem vários tipos de requisições http, entre elas tem a POST (Qdo vc vai cadastra alguma coisa nova
	//na API, login ou quem ta recebendo estas requisições) e GET (Qdo vc quer recuperar informações do BD/API)
	//Neste caso estamos querendo cadastrar um novo diretor, então usaremos a requisição POST
	
	//Requisição POST e a Rota que iremos seguir (URL das paginas de nossa aplicação)
	
	//É importante que peguemos este diretor do corpo da requisição POST do HTTP, para isso usaremos o @RequestBody
	
	//padrao de mercado para retorno de requisição ao inves de boolean é usado esta notação EntityResponse
	@PostMapping("/filmes")
	public boolean addFilme (@RequestBody FilmeDto filme) {
		
		//aqui eu passo o diretor para a camada de serviço
		//agora temos que explicar ao spring como ele deve agir com este metodo. O que ele precisa trazer
		//para o método e pegar das requisições
		return this.fs.addFilme(filme);
		
	}
	
	//o @PostMapping e @GetMapping são os chamados END POINT da nossa aplicação
	//usamos o @getMapping pq estamos querendo buscar informações 
	@GetMapping("/filmes")
	public List<FilmeDto> listaFilmes() {
		
		return this.fs.listarFilmeOrdenadoPorNome();
	}
	
	
	//nomeDiretor é uma variável que tem que vir de algum lugar. Geralmente nas requisições GET, voce não busca nada
	//no corpo da req, e sim, o vc pega do endereço da requisição GET, então para isso usaremos como rota a notação
	//a seguir: @GetMapping("/filmes/diretor/{nomediretor}"), as chaves indicam que ele fará o link com a variável 
	//nomeDiretor
	//Para vc indicar que a variavel nomeDiretor irá pegar a informação contida em {nomediretor}, deve-se utilizar
	//@PathVariable("nomediretor")
	
	@GetMapping("/filmes/diretor/{nomediretor}")
	public List<FilmeDto> listaFilmesPorDiretor(@PathVariable("nomediretor") String nomeDiretor) {
		DiretorDto diretor = new DiretorDto(nomeDiretor);
		return this.fs.listaFilmesPorDiretor(diretor);
	}

	@GetMapping("/filmes/ator/{nomeator}")
	public List<FilmeDto> listaFilmesPorAtor(@PathVariable("nomeator") String nomeAtor) {
		AtorDto ator = new AtorDto(nomeAtor);
		return this.fs.listaFilmePorAutor(ator);
	}

	
	@GetMapping("/filmes/nota/{nota}")
	public List<FilmeDto> listaFilmesPorNota(@PathVariable("nota") Float nota) {
		return this.fs.listaFilmesPorNota(nota);
	}
}
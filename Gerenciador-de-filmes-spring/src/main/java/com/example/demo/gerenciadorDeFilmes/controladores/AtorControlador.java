package com.example.demo.gerenciadorDeFilmes.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.gerenciadorDeFilmes.dtos.AtorDto;
import com.example.demo.gerenciadorDeFilmes.servicos.AtorServico;

/*@CrossOrigin ele faz com que o backend passe a escutar a requisição de outra aplicação, como a nossa em react.
Se retirar a aplicação react, frontend não recupera nada.
*/
@CrossOrigin
@RestController
public class AtorControlador {

	@Autowired
	private AtorServico as;
	
	//primeira coisa fazer. Existem vários tipos de requisições http, entre elas tem a POST (Qdo vc vai cadastra alguma coisa nova
	//na API, login ou quem ta recebendo estas requisições) e GET (Qdo vc quer recuperar informações do BD/API)
	//Neste caso estamos querendo cadastrar um novo diretor, então usaremos a requisição POST
	
	//Requisição POST e a Rota que iremos seguir (URL das paginas de nossa aplicação)
	
	//É importante que peguemos este diretor do corpo da requisição POST do HTTP, para isso usaremos o @RequestBody
	
	//padrao de mercado para retorno de requisição ao inves de boolean é usado esta notação EntityResponse
	@PostMapping("/atores")
	public boolean addAtor(@RequestBody AtorDto ator) {
		
		//aqui eu passo o diretor para a camada de serviço
		//agora temos que explicar ao spring como ele deve agir com este metodo. O que ele precisa trazer
		//para o método e pegar das requisições
		return this.as.addAtor(ator);
		
	}
	
	//o @PostMapping e @GetMapping são os chamados END POINT da nossa aplicação
	//usamos o @getMapping pq estamos querendo buscar informações 
	@GetMapping("/atores")
	public List<AtorDto> listaAtores() {
		
		return this.as.listaAtores();
	}
}
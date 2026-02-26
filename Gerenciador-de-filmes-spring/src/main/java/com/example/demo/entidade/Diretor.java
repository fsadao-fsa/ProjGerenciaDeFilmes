package com.example.demo.entidade;

import com.example.demo.gerenciadorDeFilmes.dtos.DiretorDto;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "cf-diretor")
public class Diretor {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private Long id;
	
	
	@Column(unique = true)
	private String nome;

	public Diretor() {
		
	}
	
	public Diretor(String nome) {
		this.nome = nome;
	}


	public Diretor(Long id, String nome) {
		super();
		this.id = id;
		this.nome = nome;
	}

	public Diretor(DiretorDto diretor) {
		this.nome = diretor.getNome();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	
	
}

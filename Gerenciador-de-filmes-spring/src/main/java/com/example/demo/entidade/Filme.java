package com.example.demo.entidade;

import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "cf_filme")
public class Filme {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private long id;
	
	private String nome;
	
	//cascade, diz pro spring cadastrar o filme se estes campos tabem estiverem no BD, já que são realacionados
	//Ele tenta achar o diretor dentro do BD, se não exibe erro
	@ManyToOne(cascade = CascadeType.PERSIST)
	private Diretor diretor;
	
	@ManyToMany(cascade = CascadeType.PERSIST)
	private Set<ator> elenco;
	
	private float nota;
	
	public Filme() {
		
	}
	
	public Filme(long id, String nome, Diretor diretor, Set<ator> elenco, float nota) {
		this.id = id;
		this.nome = nome;
		this.diretor = diretor;
		this.elenco = elenco;
		this.nota = nota;
	}
	
	public Filme(String nome, Diretor diretor, Set<ator> elenco, float nota) {
		this.nome = nome;
		this.diretor = diretor;
		this.elenco = elenco;
		this.nota = nota;
	}
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public Diretor getDiretor() {
		return diretor;
	}
	public void setDiretor(Diretor diretor) {
		this.diretor = diretor;
	}
	public Set<ator> getElenco() {
		return elenco;
	}
	public void setElenco(Set<ator> elenco) {
		this.elenco = elenco;
	}
	public float getNota() {
		return nota;
	}
	public void setNota(float nota) {
		this.nota = nota;
	}
	
	
}

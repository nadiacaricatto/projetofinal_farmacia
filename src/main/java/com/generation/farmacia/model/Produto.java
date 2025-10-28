package com.generation.farmacia.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "tb_produtos")
public class Produto {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "NOME DO MEDICAMENTO É OBRIGATÓRIO.")
	@Size(min = 3, max = 255, message = "O nome deve ter entre 3 e 255 caracteres!")
	@Column(nullable = false, length = 255)
	private String nome;

	@NotNull(message = "PREÇO DO MEDICAMENTO É OBRIGATÓRIO.")
	@DecimalMin(value = "0.01", message = "O preço deve ser maior que zero!")
	@Digits(integer = 10, fraction = 2, message = "O preço deve ter no máximo 10 dígitos inteiros e 2 decimais.")
	@Column(nullable = false, precision = 12, scale = 2)
	private BigDecimal preco;

	@Size(max = 5000, message = "A URL da foto deve ter no máximo 5000 caracteres!")
	@Column(length = 5000)
	private String foto;

	@NotBlank(message = "DESCRIÇÃO É OBRIGATÓRIA.")
	@Size(max = 1000, message = "A descrição deve ter no máximo 1000 caracteres!")
	@Column(length = 1000)
	private String descricao;

	@NotBlank(message = "INFORMAR LABORATÓRIO É OBRIGATÓRIO.")
	@Size(max = 255)
	private String laboratorio;

	@NotNull(message = "INFORMAR QUANTIDADE EM ESTOQUE É OBRIGATÓRIO.")
	@Min(value = 0, message = "O estoque não pode ser negativo!")
	private Integer estoque;

	@NotNull(message = "VALIDADE DO MEDICAMENTO É OBRIGATÓRIA.")
	private LocalDate validade;

	@NotBlank(message = "TIPO DO MEDICAMENTO É OBRIGATÓRIO.")
	@Size(max = 50)
	private String tipo;

	@ManyToOne
	@JsonIgnoreProperties("produtos")
	private Categoria categoria;

	// Getters e Setters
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

	public BigDecimal getPreco() {
		return preco;
	}

	public void setPreco(BigDecimal preco) {
		this.preco = preco;
	}

	public String getFoto() {
		return foto;
	}

	public void setFoto(String foto) {
		this.foto = foto;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public String getLaboratorio() {
		return laboratorio;
	}

	public void setLaboratorio(String laboratorio) {
		this.laboratorio = laboratorio;
	}

	public Integer getEstoque() {
		return estoque;
	}

	public void setEstoque(Integer estoque) {
		this.estoque = estoque;
	}

	public LocalDate getValidade() {
		return validade;
	}

	public void setValidade(LocalDate validade) {
		this.validade = validade;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}
}

package com.generation.farmacia.controller;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.generation.farmacia.model.Categoria;
import com.generation.farmacia.model.Produto;
import com.generation.farmacia.repository.CategoriaRepository;
import com.generation.farmacia.repository.ProdutosRepository;
import com.generation.farmacia.service.UsuarioService;
import com.generation.farmacia.util.JwtHelper;
import com.generation.farmacia.util.TestBuilder;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class ProdutoControllerTest {

	@Autowired
	private TestRestTemplate restTemplate;

	@Autowired
	private ProdutosRepository produtoRepository;

	@Autowired
	private CategoriaRepository categoriaRepository;

	@Autowired
	private UsuarioService usuarioService;

	private Categoria categoria;
	private Produto produto;

	private static final String USUARIO = "root@root.com";
	private static final String SENHA = "rootroot";
	private String token;

	@BeforeAll
	void setupUsuario() {
		usuarioService.cadastrarUsuario(TestBuilder.criarUsuario(null, "Root", USUARIO, SENHA));
		token = JwtHelper.obterToken(restTemplate, USUARIO, SENHA);
	}

	@BeforeEach
	void setup() {
		produtoRepository.deleteAll();
		categoriaRepository.deleteAll();

		categoria = new Categoria();
		categoria.setTipo("Medicamentos");
		categoriaRepository.save(categoria);

		produto = new Produto();
		produto.setNome("Dipirona Monoidratada");
		produto.setPreco(new BigDecimal("10.50"));
		produto.setDescricao("Analgésico");
		produto.setLaboratorio("Laboratório: EMX");
		produto.setEstoque(137);
		produto.setValidade(LocalDate.now().plusMonths(24));
		produto.setTipo("Comprimido");
		produto.setCategoria(categoria);
		produtoRepository.save(produto);
	}

	@Test
	void deveRetornarTodosProdutos() {
		HttpEntity<Void> requisicao = JwtHelper.criarRequisicaoComToken(token);
		ResponseEntity<Produto[]> resposta = restTemplate.exchange("/produtos", HttpMethod.GET, requisicao,
				Produto[].class);

		Produto[] produtos = resposta.getBody();
		assertThat(resposta.getStatusCode()).isEqualTo(HttpStatus.OK);
		assertThat(produtos).isNotEmpty();
	}
}

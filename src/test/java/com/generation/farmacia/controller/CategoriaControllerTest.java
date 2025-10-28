package com.generation.farmacia.controller;

import static org.assertj.core.api.Assertions.assertThat;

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
import com.generation.farmacia.repository.CategoriaRepository;
import com.generation.farmacia.service.UsuarioService;
import com.generation.farmacia.util.JwtHelper;
import com.generation.farmacia.util.TestBuilder;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class CategoriaControllerTest {

	@Autowired
	private CategoriaRepository categoriaRepository;

	@Autowired
	private UsuarioService usuarioService;

	@Autowired
	private TestRestTemplate restTemplate;

	private static final String USUARIO = "root@root.com";
	private static final String SENHA = "rootroot";
	private String token;

	private Categoria categoria;

	@BeforeAll
	void setupUsuario() {
		usuarioService.cadastrarUsuario(TestBuilder.criarUsuario(null, "Root", USUARIO, SENHA));
		token = JwtHelper.obterToken(restTemplate, USUARIO, SENHA);
	}

	@BeforeEach
	void setup() {
		categoriaRepository.deleteAll();

		categoria = new Categoria();
		categoria.setTipo("Medicamentos");
		categoriaRepository.save(categoria);
	}

	@Test
	void deveRetornarTodasCategorias() {
		HttpEntity<Void> requisicao = JwtHelper.criarRequisicaoComToken(token);
		ResponseEntity<Categoria[]> resposta = restTemplate.exchange("/categorias", HttpMethod.GET, requisicao,
				Categoria[].class);

		assertThat(resposta.getStatusCode()).isEqualTo(HttpStatus.OK);
		assertThat(resposta.getBody()).isNotEmpty();
	}

	@Test
	void deveCriarCategoriaComSucesso() {
		Categoria nova = new Categoria();
		nova.setTipo("Higiene");

		HttpEntity<Categoria> requisicao = JwtHelper.criarRequisicaoComToken(nova, token);
		ResponseEntity<Categoria> resposta = restTemplate.exchange("/categorias", HttpMethod.POST, requisicao,
				Categoria.class);

		assertThat(resposta.getStatusCode()).isEqualTo(HttpStatus.CREATED);
		assertThat(resposta.getBody()).isNotNull();
	}

	@Test
	void deveAtualizarCategoriaComSucesso() {
		categoria.setTipo("Medicamentos Alterados");

		HttpEntity<Categoria> requisicao = JwtHelper.criarRequisicaoComToken(categoria, token);
		ResponseEntity<Categoria> resposta = restTemplate.exchange("/categorias", HttpMethod.PUT, requisicao,
				Categoria.class);

		assertThat(resposta.getStatusCode()).isEqualTo(HttpStatus.OK);
		assertThat(resposta.getBody()).isNotNull();
	}

	@Test
	void deveDeletarCategoriaComSucesso() {
		HttpEntity<Void> requisicao = JwtHelper.criarRequisicaoComToken(token);
		ResponseEntity<Void> resposta = restTemplate.exchange("/categorias/" + categoria.getId(), HttpMethod.DELETE,
				requisicao, Void.class);

		assertThat(resposta.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);
		assertThat(categoriaRepository.findById(categoria.getId())).isEmpty();
	}
}

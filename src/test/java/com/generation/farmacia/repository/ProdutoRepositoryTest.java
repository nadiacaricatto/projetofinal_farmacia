package com.generation.farmacia.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import com.generation.farmacia.model.Categoria;
import com.generation.farmacia.model.Produto;

@DataJpaTest
@ActiveProfiles("test")
class ProdutoRepositoryTest {

	@Autowired
	private ProdutosRepository produtoRepository;

	@Autowired
	private CategoriaRepository categoriaRepository;

	private Categoria categoria;
	private Produto produto;

	@BeforeEach
	void setup() {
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
	void deveSalvarProduto() {
		Produto salvo = produtoRepository.save(produto);
		assertThat(salvo.getId()).isNotNull();
	}

	@Test
	void deveRetornarProdutoPorNome() {
		List<Produto> lista = produtoRepository.findAllByNomeContainingIgnoreCase("dipirona");
		assertThat(lista).isNotEmpty();
		assertThat(lista.get(0).getNome()).isEqualTo("Dipirona");
	}

	@Test
	void deveFiltrarPrecoMaior() {
		List<Produto> lista = produtoRepository.findByPrecoGreaterThanOrderByPreco(new BigDecimal("5"));
		assertThat(lista).isNotEmpty();
	}

	@Test
	void deveFiltrarPrecoMenor() {
		List<Produto> lista = produtoRepository.findByPrecoLessThanOrderByPrecoDesc(new BigDecimal("20"));
		assertThat(lista).isNotEmpty();
	}

	@Test
	void deveDeletarProduto() {
		produtoRepository.delete(produto);
		assertThat(produtoRepository.findById(produto.getId())).isEmpty();
	}
}

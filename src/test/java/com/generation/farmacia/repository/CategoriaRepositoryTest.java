package com.generation.farmacia.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import com.generation.farmacia.model.Categoria;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
class CategoriaRepositoryTest {

	@Autowired
	private CategoriaRepository categoriaRepository;

	private Categoria categoria;

	@BeforeEach
	void setup() {
		categoria = new Categoria();
		categoria.setTipo("Medicamentos");
		categoriaRepository.save(categoria);
	}

	@Test
	void deveRetornarCategoriaPorTipo() {
		List<Categoria> lista = categoriaRepository.findAllByTipoContainingIgnoreCase("medicamentos");
		assertThat(lista).isNotEmpty();
		assertThat(lista.get(0).getTipo()).isEqualTo("Medicamentos");
	}

	@Test
	void deveSalvarCategoria() {
		Categoria nova = new Categoria();
		nova.setTipo("Higiene");
		Categoria salva = categoriaRepository.save(nova);
		assertThat(salva.getId()).isNotNull();
	}

	@Test
	void deveDeletarCategoria() {
		categoriaRepository.delete(categoria);
		assertThat(categoriaRepository.findById(categoria.getId())).isEmpty();
	}
}

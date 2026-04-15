package br.com.nca.produtosapi;

import br.com.nca.produtosapi.dtos.ProdutoRequestDTO;
import br.com.nca.produtosapi.dtos.ProdutoResponseDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ProdutosapiApplicationTests {

	public static final String API_V_1_PRODUTOS = "/api/v1/produtos";

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@TestConfiguration
	static class ObjectMapperTestConfig {
		@Bean
		public ObjectMapper objectMapper() {
			return new ObjectMapper().findAndRegisterModules();
		}
	}

	@Test
	@Order(1)
	void deveCadastrarProduto() throws Exception {

		var request = new ProdutoRequestDTO(
				"Notebook Dell",
				5000.0,
				10
		);

		var result = mockMvc.perform(post(API_V_1_PRODUTOS)
						.contentType("application/json")
						.content(objectMapper.writeValueAsString(request)))
				.andExpect(status().isCreated())
				.andReturn();

		var content = result.getResponse().getContentAsString(StandardCharsets.UTF_8);
		var response = objectMapper.readValue(content, ProdutoResponseDTO.class);

		assertNotEquals(0, response.id());
		assertEquals(request.nome(), response.nome());
		assertEquals(request.preco(), response.preco());
		assertEquals(request.quantidade(), response.quantidade());
	}

	@Test
	@Order(2)
	void deveConsultarProdutos() throws Exception {

		mockMvc.perform(get(API_V_1_PRODUTOS)
						.accept(MediaType.APPLICATION_JSON.toString()))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$").isArray());
	}

	@Test
	@Order(3)
	void deveObterProdutoPorId() throws Exception {

		Integer idExistente = 1;

		mockMvc.perform(get(API_V_1_PRODUTOS + "/" + idExistente)
						.accept(MediaType.APPLICATION_JSON.toString()))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(idExistente));
	}

	@Test
	@Order(4)
	void deveAtualizarProduto() throws Exception {

		Integer idParaAtualizar = 1;

		var produtoAtualizado = new ProdutoRequestDTO("Produto Alterado",99.90,10);

		mockMvc.perform(put(API_V_1_PRODUTOS + "/" +  idParaAtualizar)
						.contentType(MediaType.APPLICATION_JSON.toString())
						.content(objectMapper.writeValueAsString(produtoAtualizado)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.nome").value("Produto Alterado"));
	}

	@Test
	@Order(5)
	void deveExcluirProduto() throws Exception {

		Integer idParaExcluir = 1;

		mockMvc.perform(delete(API_V_1_PRODUTOS + "/" + idParaExcluir))
				.andExpect(status().isNoContent());
	}
}

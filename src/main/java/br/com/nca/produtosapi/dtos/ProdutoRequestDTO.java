package br.com.nca.produtosapi.dtos;

public record ProdutoRequestDTO(
        String nome,
        Double preco,
        Integer quantidade
) {
}

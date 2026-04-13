package br.com.nca.produtosapi.dtos;

public record ProdutoResponseDTO(
        Integer id,
        String nome,
        Double preco,
        Integer quantidade,
        Double total
) {
}

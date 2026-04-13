package br.com.nca.produtosapi.services;

import br.com.nca.produtosapi.dtos.ProdutoRequestDTO;
import br.com.nca.produtosapi.dtos.ProdutoResponseDTO;
import br.com.nca.produtosapi.entities.Produto;
import br.com.nca.produtosapi.repositories.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProdutoService {

    private ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public ProdutoResponseDTO criar(ProdutoRequestDTO request) {

        var produto = new Produto();

        produto.setNome(request.nome());
        produto.setPreco(BigDecimal.valueOf(request.preco()));
        produto.setQuantidade(request.quantidade());

        produto = repository.save(produto);

        return toResponseDTO(produto);
    }

    public ProdutoResponseDTO atualizar(Integer id, ProdutoRequestDTO request) {

        var produto = repository
                .findById(id).orElseThrow(() -> new IllegalArgumentException("Produto não encontrado para edição"));

        produto.setNome(request.nome());
        produto.setPreco(BigDecimal.valueOf(request.preco()));
        produto.setQuantidade(request.quantidade());

        produto = repository.save(produto);

        return toResponseDTO(produto);
    }

    public ProdutoResponseDTO excluir(Integer id) {

        var produto = repository
                .findById(id).orElseThrow(() -> new IllegalArgumentException("Produto não encontrado para exclusão"));

        repository.delete(produto);

        return toResponseDTO(produto);
    }

    public ProdutoResponseDTO obterPorId(Integer id) {

        var produto = repository
                .findById(id).orElseThrow(() -> new IllegalArgumentException("Produto não encontrado"));

        return toResponseDTO(produto);
    }

    public List<ProdutoResponseDTO> consultar() {

        var produtos = repository.findAll();

        return produtos.stream().map(this::toResponseDTO).toList();
    }


    private ProdutoResponseDTO toResponseDTO(Produto produto) {
        return new ProdutoResponseDTO(produto.getId(),
                produto.getNome(), produto.getPreco().doubleValue(),
                produto.getQuantidade(),
                produto.getPreco().doubleValue() * produto.getQuantidade());
    }
}

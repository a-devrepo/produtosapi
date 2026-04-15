package br.com.nca.produtosapi.controllers;

import br.com.nca.produtosapi.dtos.ProdutoRequestDTO;
import br.com.nca.produtosapi.services.ProdutoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/produtos")
public class ProdutosController {

    private ProdutoService service;

    public ProdutosController(ProdutoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> post(@RequestBody ProdutoRequestDTO request){
        var response = service.criar(request);
        return ResponseEntity.status(201).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> put(@PathVariable Integer id,@RequestBody ProdutoRequestDTO request){
        var response = service.atualizar(id,request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id){
        service.excluir(id);
        return ResponseEntity.status(204).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id){
        var response = service.obterPorId(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<?> getAll(){
        var response = service.consultar();
        return ResponseEntity.ok(response);
    }
}

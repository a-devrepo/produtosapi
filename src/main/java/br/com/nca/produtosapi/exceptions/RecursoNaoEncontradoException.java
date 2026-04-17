package br.com.nca.produtosapi.exceptions;

public class RecursoNaoEncontradoException extends RuntimeException {

    @Override
    public String getMessage() {
        return "Recurso não encontrado";
    }
}

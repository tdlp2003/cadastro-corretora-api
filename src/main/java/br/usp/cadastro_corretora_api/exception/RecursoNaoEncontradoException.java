package br.usp.cadastro_corretora_api.exception;

// Essa classe representa um erro específico para quando algo não for encontrado.
//
// Exemplo:
// O usuário tenta buscar a corretora de código 10,
// mas não existe nenhuma corretora com esse código no banco.
public class RecursoNaoEncontradoException extends RuntimeException {

    // O construtor recebe a mensagem de erro que será exibida.
    public RecursoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
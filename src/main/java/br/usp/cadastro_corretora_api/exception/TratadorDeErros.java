package br.usp.cadastro_corretora_api.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

// Essa anotação faz com que esta classe "observe" os erros que acontecem nos Controllers.
//
// Quando alguma exceção acontece, essa classe pode interceptar o erro
// e devolver uma resposta mais organizada para quem chamou a API.
@RestControllerAdvice
public class TratadorDeErros {

    // Este método trata erros de validação dos DTOs.
    //
    // Exemplo:
    // - razão social vazia
    // - CNPJ com menos de 14 números
    // - aptaNegociacao não enviado
    //
    // Esses erros vêm das anotações @NotBlank, @Pattern e @NotNull.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> tratarErroDeValidacao(MethodArgumentNotValidException exception) {

        // Criamos um Map para devolver os erros em formato JSON.
        //
        // Exemplo de resposta:
        // {
        //   "cnpj": "O CNPJ deve conter exatamente 14 números.",
        //   "razaoSocial": "A razão social é obrigatória."
        // }
        Map<String, String> erros = new HashMap<>();

        // Percorre todos os campos que tiveram erro de validação.
        exception.getBindingResult().getFieldErrors().forEach(erro -> {

            // A chave será o nome do campo.
            // O valor será a mensagem definida no DTO.
            erros.put(erro.getField(), erro.getDefaultMessage());
        });

        // Retorna status 400 Bad Request,
        // pois os dados enviados pelo usuário estão inválidos.
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erros);
    }

    // Este método trata quando algum recurso não é encontrado.
    //
    // Exemplo:
    // buscar, atualizar ou inativar uma corretora que não existe.
    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<Map<String, String>> tratarRecursoNaoEncontrado(RecursoNaoEncontradoException exception) {

        Map<String, String> erro = new HashMap<>();

        // Coloca a mensagem da exceção no JSON de resposta.
        erro.put("erro", exception.getMessage());

        // Retorna status 404 Not Found.
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
    }

    // Este método trata erros de regra de negócio simples.
    //
    // Exemplo:
    // tentar cadastrar uma corretora com CNPJ já existente.
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> tratarArgumentoInvalido(IllegalArgumentException exception) {

        Map<String, String> erro = new HashMap<>();

        erro.put("erro", exception.getMessage());

        // Retorna status 400 Bad Request.
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro);
    }
}
package br.usp.cadastro_corretora_api.controller;

import br.usp.cadastro_corretora_api.dto.CorretoraRequestDTO;
import br.usp.cadastro_corretora_api.dto.CorretoraResponseDTO;
import br.usp.cadastro_corretora_api.service.CorretoraService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// A anotação @RestController indica que esta classe recebe requisições HTTP
// e devolve respostas no formato JSON.
//
// Em outras palavras, essa é a camada de entrada da API.
@RestController

// Define o caminho base de todos os endpoints desta classe.
//
// Como a especificação fala em versionamento de endpoints,
// usamos /v1 para indicar a versão 1 da API.
//
// Todos os endpoints abaixo começam com:
// /v1/cadastros/corretora
@RequestMapping("/v1/cadastros/corretora")
public class CorretoraController {

    // Service que contém as regras de negócio do CRUD.
    private final CorretoraService corretoraService;

    // Injeção de dependência via construtor.
    //
    // O Spring entrega automaticamente uma instância de CorretoraService para o Controller usar.
    public CorretoraController(CorretoraService corretoraService) {
        this.corretoraService = corretoraService;
    }

    // Endpoint para cadastrar uma nova corretora.
    //
    // Método HTTP: POST
    // URL: /v1/cadastros/corretora
    //
    // Exemplo de JSON esperado:
    // {
    //   "razaoSocial": "XP Investimentos",
    //   "cnpj": "12345678000190",
    //   "aptaNegociacao": true
    // }
    @PostMapping
    public ResponseEntity<CorretoraResponseDTO> cadastrar(@RequestBody @Valid CorretoraRequestDTO dto) {

        // @RequestBody indica que os dados virão no corpo da requisição.
        // @Valid ativa as validações definidas no DTO.
        CorretoraResponseDTO resposta = corretoraService.cadastrar(dto);

        // Retorna HTTP 201 Created, pois um novo recurso foi criado.
        return ResponseEntity.status(HttpStatus.CREATED).body(resposta);
    }

    // Endpoint para listar todas as corretoras cadastradas.
    //
    // Método HTTP: GET
    // URL: /v1/cadastros/corretora
    @GetMapping
    public ResponseEntity<List<CorretoraResponseDTO>> listar() {

        List<CorretoraResponseDTO> resposta = corretoraService.listar();

        // Retorna HTTP 200 OK com a lista de corretoras.
        return ResponseEntity.ok(resposta);
    }

    // Endpoint para buscar uma corretora específica pelo código.
    //
    // Método HTTP: GET
    // URL: /v1/cadastros/corretora/{codigo}
    //
    // Exemplo:
    // /v1/cadastros/corretora/1
    @GetMapping("/{codigo}")
    public ResponseEntity<CorretoraResponseDTO> buscarPorCodigo(@PathVariable Long codigo) {

        // @PathVariable pega o valor que veio na URL.
        //
        // Exemplo:
        // URL /v1/cadastros/corretora/1
        // codigo = 1
        CorretoraResponseDTO resposta = corretoraService.buscarPorCodigo(codigo);

        return ResponseEntity.ok(resposta);
    }

    // Endpoint para atualizar uma corretora existente.
    //
    // Método HTTP: PUT
    // URL: /v1/cadastros/corretora/{codigo}
    @PutMapping("/{codigo}")
    public ResponseEntity<CorretoraResponseDTO> atualizar(
            @PathVariable Long codigo,
            @RequestBody @Valid CorretoraRequestDTO dto
    ) {

        // Busca a corretora pelo código e atualiza os dados com base no corpo da requisição.
        CorretoraResponseDTO resposta = corretoraService.atualizar(codigo, dto);

        return ResponseEntity.ok(resposta);
    }

    // Endpoint para inativar uma corretora pelo código.
    //
    // Método HTTP: DELETE
    // URL: /v1/cadastros/corretora/{codigo}
    @DeleteMapping("/{codigo}")
    public ResponseEntity<Void> inativar(@PathVariable Long codigo) {

        // Chama o service para inativar.
        corretoraService.inativar(codigo);

        // Retorna HTTP 204 No Content.
        //
        // Isso significa que a operação deu certo, mas não existe conteúdo para devolver no corpo da resposta.
        return ResponseEntity.noContent().build();
    }
}
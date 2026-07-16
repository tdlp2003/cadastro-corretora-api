package br.usp.cadastro_corretora_api.service;

import br.usp.cadastro_corretora_api.dto.CorretoraRequestDTO;
import br.usp.cadastro_corretora_api.dto.CorretoraResponseDTO;
import br.usp.cadastro_corretora_api.exception.RecursoNaoEncontradoException;
import br.usp.cadastro_corretora_api.model.Corretora;
import br.usp.cadastro_corretora_api.repository.CorretoraRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// A anotação @Service indica que esta classe é uma camada de serviço.
//
// A camada de serviço é responsável pelas regras de negócio da aplicação.
// O Controller recebe a requisição HTTP, chama o Service, e o Service usa o Repository para acessar o banco de dados.
@Service
public class CorretoraService {

    // Repository usado para acessar a tabela de corretoras no banco.
    private final CorretoraRepository corretoraRepository;

    // Injeção de dependência via construtor.
    //
    // O Spring cria automaticamente uma implementação de CorretoraRepository e entrega essa instância para o Service.
    public CorretoraService(CorretoraRepository corretoraRepository) {
        this.corretoraRepository = corretoraRepository;
    }

    // Método responsável por cadastrar uma nova corretora.
    public CorretoraResponseDTO cadastrar(CorretoraRequestDTO dto) {

        // Regra de negócio:
        // Não permitir cadastrar duas corretoras com o mesmo CNPJ.
        if (corretoraRepository.existsByCnpj(dto.getCnpj())) {
            throw new IllegalArgumentException("Já existe uma corretora cadastrada com esse CNPJ.");
        }

        // Cria uma nova entidade Corretora.
        // A entidade é o objeto que será salvo no banco.
        Corretora corretora = new Corretora();

        // Copia os dados recebidos no DTO para a entidade.
        String nome = dto.getNome() != null ? dto.getNome() : dto.getRazaoSocial();
        corretora.setNome(nome);
        corretora.setRazaoSocial(dto.getRazaoSocial());

        corretora.setCnpj(dto.getCnpj());
        corretora.setAptaNegociacao(dto.getAptaNegociacao());

        // Salva a corretora no banco.
        //
        // O método save vem pronto do JpaRepository.
        // Como a corretora ainda não tem código, o JPA entende que deve inserir.
        Corretora corretoraSalva = corretoraRepository.save(corretora);

        // Converte a entidade salva em DTO de resposta.
        // Assim a API devolve um objeto mais adequado para quem chamou.
        return new CorretoraResponseDTO(corretoraSalva);
    }

    // Método responsável por listar todas as corretoras.
    public List<CorretoraResponseDTO> listar() {

        // findAll busca todos os registros da tabela.
        //
        // Depois usamos stream para transformar cada Corretora em CorretoraResponseDTO.
        return corretoraRepository.findAll()
                .stream()
                .map(CorretoraResponseDTO::new)
                .toList();
    }

    // Método responsável por buscar uma corretora pelo código.
    public CorretoraResponseDTO buscarPorCodigo(Long codigo) {

        // Busca a entidade no banco.
        // Se não existir, o método auxiliar lança erro 404.
        Corretora corretora = buscarEntidadePorCodigo(codigo);

        // Converte a entidade encontrada em DTO de resposta.
        return new CorretoraResponseDTO(corretora);
    }

    // Método responsável por atualizar uma corretora existente.
    public CorretoraResponseDTO atualizar(Long codigo, CorretoraRequestDTO dto) {

        // Primeiro busca a corretora no banco.
        // Se não existir, lança erro.
        Corretora corretora = buscarEntidadePorCodigo(codigo);

        // Regra de negócio:
        // Se o CNPJ informado já existir em outra corretora, não pode atualizar.
        corretoraRepository.findByCnpj(dto.getCnpj()).ifPresent(corretoraComMesmoCnpj -> {

            // Se encontrou uma corretora com o mesmo CNPJ,
            // mas o código dela é diferente do código que estamos atualizando,
            // significa que o CNPJ pertence a outra corretora.
            if (!corretoraComMesmoCnpj.getCodigo().equals(codigo)) {
                throw new IllegalArgumentException("Já existe outra corretora cadastrada com esse CNPJ.");
            }
        });

        // Atualiza os campos da entidade com os dados recebidos.
        corretora.setRazaoSocial(dto.getRazaoSocial());
        corretora.setNome(dto.getRazaoSocial());
        corretora.setCnpj(dto.getCnpj());
        corretora.setAptaNegociacao(dto.getAptaNegociacao());

        // Salva a entidade atualizada.
        //
        // Como ela já tem código, o JPA entende que deve atualizar,
        // não inserir uma nova.
        Corretora corretoraAtualizada = corretoraRepository.save(corretora);

        // Retorna os dados atualizados.
        return new CorretoraResponseDTO(corretoraAtualizada);
    }

    // Método responsável por excluir uma corretora.
    public void excluir(Long codigo) {

        // Busca a corretora primeiro.
        // Isso garante que, se ela não existir, retornamos erro 404.
        Corretora corretora = buscarEntidadePorCodigo(codigo);

        // Exclui a corretora do banco.
        corretoraRepository.delete(corretora);
    }

    // Método auxiliar privado.
    //
    // Ele só é usado dentro do Service.
    // Serve para evitar repetir a mesma lógica de busca várias vezes.
    private Corretora buscarEntidadePorCodigo(Long codigo) {

        // findById retorna um Optional, porque pode encontrar ou não.
        //
        // Se encontrar, retorna a corretora.
        // Se não encontrar, lança RecursoNaoEncontradoException.
        return corretoraRepository.findById(codigo)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Corretora não encontrada."));
    }
}
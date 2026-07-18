package br.usp.cadastro_corretora_api.repository;

import br.usp.cadastro_corretora_api.model.Corretora;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// O Repository é a camada responsável por acessar o banco de dados.
//
// Ao estender JpaRepository<Corretora, Long>, o Spring já cria vários métodos prontos,
// como:
// - save()       -> salvar ou atualizar
// - findAll()    -> listar tudo
// - findById()   -> buscar por código
// - delete()     -> inativar
// - existsById() -> verificar se existe
//
// Corretora é a entidade que será persistida.
// Long é o tipo do campo de ID/código da entidade.
public interface CorretoraRepository extends JpaRepository<Corretora, Long> {

    // Busca uma corretora pelo CNPJ.
    //
    // O Optional é usado porque pode existir ou não uma corretora com esse CNPJ.
    // Se encontrar, ele retorna a corretora.
    // Se não encontrar, retorna vazio.
    Optional<Corretora> findByCnpj(String cnpj);

    // Verifica se já existe alguma corretora cadastrada com esse CNPJ.
    //
    // Vamos usar isso no cadastro para impedir CNPJ duplicado.
    boolean existsByCnpj(String cnpj);
}
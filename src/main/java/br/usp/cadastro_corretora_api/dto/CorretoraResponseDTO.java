package br.usp.cadastro_corretora_api.dto;

import br.usp.cadastro_corretora_api.model.Corretora;

import java.time.LocalDateTime;

// Este DTO representa os dados que a API devolve para o usuário.
//
// Ele é usado para responder requisições como:
// - cadastrar corretora
// - listar corretoras
// - buscar corretora por código
// - atualizar corretora
public class CorretoraResponseDTO {

    private Long codigo;
    private String razaoSocial;
    private String nome;
    private String cnpj;
    private Boolean aptaNegociacao;
    private LocalDateTime dataHoraCriacao;
    private LocalDateTime dataHoraAtualizacao;

    // Construtor que recebe uma entidade Corretora e copia os dados dela para o DTO.
    //
    // Isso é útil porque o banco trabalha com a entidade,
    // mas a API devolve o DTO.
    public CorretoraResponseDTO(Corretora corretora) {
        this.codigo = corretora.getCodigo();
        this.nome = corretora.getNome();
        this.razaoSocial = corretora.getRazaoSocial();
        this.cnpj = corretora.getCnpj();
        this.aptaNegociacao = corretora.getAptaNegociacao();
        this.dataHoraCriacao = corretora.getDataHoraCriacao();
        this.dataHoraAtualizacao = corretora.getDataHoraAtualizacao();
    }

    public Long getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public String getCnpj() {
        return cnpj;
    }

    public Boolean getAptaNegociacao() {
        return aptaNegociacao;
    }

    public LocalDateTime getDataHoraCriacao() {
        return dataHoraCriacao;
    }

    public LocalDateTime getDataHoraAtualizacao() {
        return dataHoraAtualizacao;
    }
}
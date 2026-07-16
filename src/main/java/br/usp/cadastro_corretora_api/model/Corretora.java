package br.usp.cadastro_corretora_api.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.time.ZoneId;

// Indica que essa classe representa uma tabela no banco de dados.
@Entity

// Define o nome da tabela que será criada/usada no PostgreSQL.
@Table(name = "corretoras")
public class Corretora {
    // Defininido o fuso horário de São Paulo para uso em data/hora.
    private static final ZoneId ZONA_SAO_PAULO = ZoneId.of("America/Sao_Paulo");

    // Chave primária da tabela.
    @Id

    // O banco vai gerar o código automaticamente.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;

    // Razão social da corretora.
    // Campo obrigatório no banco.
    @Column(name = "razao_social", nullable = false, length = 150)
    private String razaoSocial;

    // CNPJ da corretora.
    // unique = true impede CNPJ duplicado.
    @Column(nullable = false, unique = true, length = 14)
    private String cnpj;

    // Indica se a corretora está apta a negociar.
    @Column(name = "apta_negociacao", nullable = false)
    private Boolean aptaNegociacao;

    // Data/hora de criação do registro.
    @Column(name = "data_hora_criacao", nullable = false)
    private LocalDateTime dataHoraCriacao;

    // Data/hora da última atualização.
    @Column(name = "data_hora_atualizacao", nullable = false)
    private LocalDateTime dataHoraAtualizacao;

    // Construtor vazio obrigatório para o JPA funcionar.
    public Corretora() {
    }

    // Executa automaticamente antes de inserir um novo registro.
    @PrePersist
    public void antesDeCriar() {
        LocalDateTime agora = LocalDateTime.now(ZONA_SAO_PAULO);
        this.dataHoraCriacao = agora;
        this.dataHoraAtualizacao = agora;
    }

    // Executa automaticamente antes de atualizar um registro existente.
    @PreUpdate
    public void antesDeAtualizar() {
        this.dataHoraAtualizacao = LocalDateTime.now(ZONA_SAO_PAULO);
    }

    public Long getCodigo() {
        return codigo;
    }

    public void setCodigo(Long codigo) {
        this.codigo = codigo;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public Boolean getAptaNegociacao() {
        return aptaNegociacao;
    }

    public void setAptaNegociacao(Boolean aptaNegociacao) {
        this.aptaNegociacao = aptaNegociacao;
    }

    public LocalDateTime getDataHoraCriacao() {
        return dataHoraCriacao;
    }

    public void setDataHoraCriacao(LocalDateTime dataHoraCriacao) {
        this.dataHoraCriacao = dataHoraCriacao;
    }

    public LocalDateTime getDataHoraAtualizacao() {
        return dataHoraAtualizacao;
    }

    public void setDataHoraAtualizacao(LocalDateTime dataHoraAtualizacao) {
        this.dataHoraAtualizacao = dataHoraAtualizacao;
    }
}
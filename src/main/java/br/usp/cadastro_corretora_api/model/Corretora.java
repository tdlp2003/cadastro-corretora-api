package br.usp.cadastro_corretora_api.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;

// Indica que essa classe representa uma tabela no banco de dados.
@Entity

// Define o nome da tabela que será criada/usada no PostgreSQL.
@Table(name = "corretora")
public class Corretora {

    private static final ZoneId ZONA_SAO_PAULO = ZoneId.of("America/Sao_Paulo");

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;

    @Column(name = "nome", nullable = false, length = 150)
    private String nome;

    @Column(name = "cnpj", nullable = false, unique = true, length = 14)
    private String cnpj;

    @Column(name = "apta_negociacao", nullable = false)
    private Boolean aptaNegociacao;

    @Column(name = "data_criacao", nullable = false)
    private LocalDate dataCriacao;

    @Column(name = "data_atualizacao", nullable = false)
    private LocalDate dataAtualizacao;

    @Column(name = "data_hora_criacao", nullable = false)
    private LocalDateTime dataHoraCriacao;

    @Column(name = "data_hora_atualizacao", nullable = false)
    private LocalDateTime dataHoraAtualizacao;

    @Column(name = "razao_social", nullable = false, length = 150)
    private String razaoSocial;

    public Corretora() {
    }

    @PrePersist
    public void antesDeCriar() {
        LocalDateTime agora = LocalDateTime.now(ZONA_SAO_PAULO);
  
        this.dataCriacao = agora.toLocalDate();
        this.dataAtualizacao = agora.toLocalDate();
        this.dataHoraCriacao = agora;
        this.dataHoraAtualizacao = agora;

        // Como o banco tem "nome" e "razao_social",
        // preenche os dois com o mesmo valor caso um deles esteja vazio.
        if (this.nome == null && this.razaoSocial != null) {
            this.nome = this.razaoSocial;
        }

        if (this.razaoSocial == null && this.nome != null) {
            this.razaoSocial = this.nome;
        }
    }

    @PreUpdate
    public void antesDeAtualizar() {
        LocalDateTime agora = LocalDateTime.now();

        this.dataAtualizacao = agora.toLocalDate();
        this.dataHoraAtualizacao = agora;

        if (this.nome == null && this.razaoSocial != null) {
            this.nome = this.razaoSocial;
        }

        if (this.razaoSocial == null && this.nome != null) {
            this.razaoSocial = this.nome;
        }
    }

    public Long getCodigo() {
        return codigo;
    }

    public void setCodigo(Long codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }


    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        if (cnpj != null) {
            this.cnpj = cnpj.replaceAll("\\D", "");
        } else {
            this.cnpj = null;
        }
    }

    public Boolean getAptaNegociacao() {
        return aptaNegociacao;
    }

    public void setAptaNegociacao(Boolean aptaNegociacao) {
        this.aptaNegociacao = aptaNegociacao;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public LocalDate getDataAtualizacao() {
        return dataAtualizacao;
    }

    public void setDataAtualizacao(LocalDate dataAtualizacao) {
        this.dataAtualizacao = dataAtualizacao;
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

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
        this.nome = razaoSocial;
    }
}
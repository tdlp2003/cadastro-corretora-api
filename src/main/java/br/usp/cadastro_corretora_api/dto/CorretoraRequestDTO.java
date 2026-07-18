package br.usp.cadastro_corretora_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

// Este DTO representa os dados que o usuário envia para cadastrar ou atualizar uma corretora.
//
// Exemplo de JSON recebido pela API:
// {
//   "razaoSocial": "XP Investimentos",
//   "cnpj": "12345678000190",
//   "aptaNegociacao": true
// }
public class CorretoraRequestDTO {

    // Valida que o nome não pode ser nulo, vazio ou conter apenas espaços.
    @NotBlank(message = "O nome é obrigatório.")
    private String nome;

    // Valida que a razão social não pode ser nula, vazia ou conter apenas espaços.
    @NotBlank(message = "A razão social é obrigatória.")
    private String razaoSocial;

    // Valida que o CNPJ é obrigatório.
    @NotBlank(message = "O CNPJ é obrigatório.")

    // Validação básica do CNPJ:
    // exige exatamente 14 números.
    //
    // Exemplo válido:
    // 12345678000190
    //
    // Também aceitamos CNPJ formatado no setter, pois removemos caracteres não numéricos.
    @Pattern(regexp = "\\d{14}", message = "O CNPJ deve conter exatamente 14 números.")
    private String cnpj;

    // Valida que o campo precisa ser enviado como true ou false.
    @NotNull(message = "O campo aptaNegociacao é obrigatório.")
    private Boolean aptaNegociacao;

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

    public String getCnpj() {
        return cnpj;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCnpj(String cnpj) {
        // Remove tudo que não for número.
        //
        // Exemplo:
        // "12.345.678/0001-90" vira "12345678000190".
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
}
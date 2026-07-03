

# cadastro-corretora-api

API responsável pelo **CRUD de Corretoras** da plataforma de negociação de ativos financeiros.

Este microsserviço faz parte do domínio de **cadastro** do sistema distribuído e tem como responsabilidade gerenciar as corretoras cadastradas na plataforma, permitindo criar, consultar, atualizar e remover registros.

A API foi desenvolvida em **Java com Spring Boot**, utilizando **Spring Web**, **Spring Data JPA**, **Bean Validation**, **PostgreSQL**, **Gradle** e estrutura preparada para execução com **Docker** e deploy em **EC2**.

---

## Funcionalidades

A API permite realizar as seguintes operações sobre a entidade `Corretora`:

* Cadastrar uma nova corretora;
* Listar todas as corretoras cadastradas;
* Buscar uma corretora pelo código;
* Atualizar os dados de uma corretora;
* Excluir uma corretora;
* Validar dados obrigatórios;
* Impedir cadastro de CNPJ duplicado.

---

## Entidade Corretora

A entidade `Corretora` representa uma instituição financeira responsável por intermediar operações realizadas por investidores na plataforma.

### Campos da entidade

| Campo                   | Descrição                                             |
| ----------------------- | ------------------------------------------------------- |
| `codigo`              | Identificador único da corretora                       |
| `razaoSocial`         | Nome/Razão social da corretora                         |
| `cnpj`                | Cadastro Nacional da Pessoa Jurídica                   |
| `aptoNegociacao`      | Indica se a corretora está apta a operar na plataforma |
| `dataHoraCriacao`     | Data e hora em que o registro foi criado                |
| `dataHoraAtualizacao` | Data e hora da última atualização do registro        |

---

## Tecnologias utilizadas

* Java 17
* Spring Boot
* Spring Web
* Spring Data JPA
* Bean Validation
* PostgreSQL
* Gradle
* Docker
* GitHub Actions

---

## Estrutura do projeto

```text
cadastro-corretora-api/
├── .github/
│   └── workflows/
│       ├── release.yml
│       └── deploy.yml
├── src/
│   └── main/
│       ├── java/
│       │   └── br/
│       │       └── usp/
│       │           └── cadastro_corretora_api/
│       │               ├── controller/
│       │               │   └── CorretoraController.java
│       │               ├── dto/
│       │               │   ├── CorretoraRequestDTO.java
│       │               │   └── CorretoraResponseDTO.java
│       │               ├── exception/
│       │               │   ├── RecursoNaoEncontradoException.java
│       │               │   └── TratadorDeErros.java
│       │               ├── model/
│       │               │   └── Corretora.java
│       │               ├── repository/
│       │               │   └── CorretoraRepository.java
│       │               ├── service/
│       │               │   └── CorretoraService.java
│       │               └── CadastroCorretoraApiApplication.java
│       └── resources/
│           └── application.properties
├── build.gradle
├── gradlew
├── gradlew.bat
├── Dockerfile
├── docker-compose.yml
└── .gitignore
```

---

## Explicação das camadas

### `model`

Contém a entidade principal da aplicação.

#### `Corretora.java`

Representa a tabela `corretoras` no banco de dados.

Essa classe possui as anotações JPA responsáveis por mapear os atributos Java para colunas no PostgreSQL.

Também possui métodos automáticos para preencher as datas de criação e atualização:

* `@PrePersist`: executado antes de criar um novo registro;
* `@PreUpdate`: executado antes de atualizar um registro existente.

---

### `repository`

Contém a interface responsável pela comunicação com o banco de dados.

#### `CorretoraRepository.java`

Estende `JpaRepository`, permitindo utilizar métodos prontos do Spring Data JPA, como:

* `save()`;
* `findAll()`;
* `findById()`;
* `delete()`;
* `existsById()`.

Além disso, foram criados métodos específicos para a regra de negócio do CNPJ:

```java
Optional<Corretora> findByCnpj(String cnpj);

boolean existsByCnpj(String cnpj);
```

Esses métodos são usados para buscar corretoras por CNPJ e impedir o cadastro de CNPJ duplicado.

---

### `dto`

Contém os objetos usados para entrada e saída de dados da API.

DTO significa **Data Transfer Object**.

O uso de DTOs evita expor diretamente a entidade do banco de dados nas requisições e respostas da API.

#### `CorretoraRequestDTO.java`

Representa os dados recebidos nas requisições de cadastro e atualização.

Exemplo de JSON recebido pela API:

```json
{
  "razaoSocial": "XP Investimentos",
  "cnpj": "12345678000190",
  "aptoNegociacao": true
}
```

Esse DTO também contém validações básicas:

* `razaoSocial` é obrigatória;
* `cnpj` é obrigatório;
* `cnpj` deve conter exatamente 14 números;
* `aptoNegociacao` é obrigatório.

Caso o CNPJ seja enviado com pontos, barra ou traço, o setter remove os caracteres não numéricos.

Exemplo:

```text
12.345.678/0001-90
```

é convertido para:

```text
12345678000190
```

#### `CorretoraResponseDTO.java`

Representa os dados devolvidos pela API.

Exemplo de resposta:

```json
{
  "codigo": 1,
  "razaoSocial": "XP Investimentos",
  "cnpj": "12345678000190",
  "aptoNegociacao": true,
  "dataHoraCriacao": "2026-07-02T22:28:14.8304814",
  "dataHoraAtualizacao": "2026-07-02T22:28:14.8314846"
}
```

---

### `service`

Contém as regras de negócio da aplicação.

#### `CorretoraService.java`

Essa classe concentra a lógica do CRUD de corretoras.

Responsabilidades:

* Cadastrar corretora;
* Listar corretoras;
* Buscar corretora por código;
* Atualizar corretora;
* Excluir corretora;
* Validar CNPJ duplicado;
* Lançar erro caso uma corretora não seja encontrada.

A camada de serviço utiliza o `CorretoraRepository` para acessar o banco de dados.

---

### `controller`

Contém os endpoints REST da API.

#### `CorretoraController.java`

Essa classe recebe as requisições HTTP e chama os métodos da camada de serviço.

Caminho base da API:

```text
/v1/corretoras
```

O uso de `/v1` indica a versão da API, seguindo o padrão de versionamento definido para o projeto.

---

### `exception`

Contém as classes responsáveis pelo tratamento de erros.

#### `RecursoNaoEncontradoException.java`

Exceção personalizada usada quando uma corretora não é encontrada.

Exemplo:

```text
Corretora não encontrada.
```

#### `TratadorDeErros.java`

Classe responsável por interceptar exceções e retornar respostas padronizadas em JSON.

Ela trata principalmente:

* Erros de validação;
* Recurso não encontrado;
* Regras de negócio inválidas, como CNPJ duplicado.

Exemplo de erro de validação:

```json
{
  "cnpj": "O CNPJ deve conter exatamente 14 números."
}
```

Exemplo de erro de recurso não encontrado:

```json
{
  "erro": "Corretora não encontrada."
}
```

---

## Endpoints da API

### Cadastrar corretora

```http
POST /v1/corretoras
```

Exemplo de requisição:

```bash
curl -X POST http://localhost:8080/v1/corretoras \
  -H "Content-Type: application/json" \
  -d '{"razaoSocial":"XP Investimentos","cnpj":"12345678000190","aptoNegociacao":true}'
```

Exemplo de resposta:

```json
{
  "codigo": 1,
  "razaoSocial": "XP Investimentos",
  "cnpj": "12345678000190",
  "aptoNegociacao": true,
  "dataHoraCriacao": "2026-07-02T22:28:14.8304814",
  "dataHoraAtualizacao": "2026-07-02T22:28:14.8314846"
}
```

---

### Listar corretoras

```http
GET /v1/corretoras
```

Exemplo:

```bash
curl http://localhost:8080/v1/corretoras
```

Exemplo de resposta:

```json
[
  {
    "codigo": 1,
    "razaoSocial": "XP Investimentos",
    "cnpj": "12345678000190",
    "aptoNegociacao": true,
    "dataHoraCriacao": "2026-07-02T22:28:14.8304814",
    "dataHoraAtualizacao": "2026-07-02T22:28:14.8314846"
  }
]
```

Caso não existam corretoras cadastradas, a API retorna uma lista vazia:

```json
[]
```

---

### Buscar corretora por código

```http
GET /v1/corretoras/{codigo}
```

Exemplo:

```bash
curl http://localhost:8080/v1/corretoras/1
```

---

### Atualizar corretora

```http
PUT /v1/corretoras/{codigo}
```

Exemplo:

```bash
curl -X PUT http://localhost:8080/v1/corretoras/1 \
  -H "Content-Type: application/json" \
  -d '{"razaoSocial":"XP Investimentos Atualizada","cnpj":"12345678000190","aptoNegociacao":false}'
```

---

### Excluir corretora

```http
DELETE /v1/corretoras/{codigo}
```

Exemplo:

```bash
curl -X DELETE http://localhost:8080/v1/corretoras/1
```

Quando a exclusão é realizada com sucesso, a API retorna status:

```text
204 No Content
```

---

## Validações implementadas

A API possui validações básicas para garantir a consistência dos dados.

### Razão social obrigatória

O campo `razaoSocial` não pode ser vazio.

Exemplo inválido:

```json
{
  "razaoSocial": "",
  "cnpj": "12345678000190",
  "aptoNegociacao": true
}
```

---

### CNPJ obrigatório e com 14 números

O campo `cnpj` deve conter exatamente 14 números.

Exemplo inválido:

```json
{
  "razaoSocial": "Corretora Teste",
  "cnpj": "123",
  "aptoNegociacao": true
}
```

Resposta esperada:

```json
{
  "cnpj": "O CNPJ deve conter exatamente 14 números."
}
```

---

### Campo `aptoNegociacao` obrigatório

O campo `aptoNegociacao` deve ser enviado como `true` ou `false`.

Exemplo válido:

```json
{
  "razaoSocial": "XP Investimentos",
  "cnpj": "12345678000190",
  "aptoNegociacao": true
}
```

---

### CNPJ duplicado

A API não permite cadastrar duas corretoras com o mesmo CNPJ.

Resposta esperada:

```json
{
  "erro": "Já existe uma corretora cadastrada com esse CNPJ."
}
```

---

## Configuração do banco de dados

A aplicação usa PostgreSQL.

As configurações ficam no arquivo:

```text
src/main/resources/application.properties
```

Configuração recomendada:

```properties
spring.application.name=cadastro-corretora-api

server.port=8080

spring.datasource.url=${DB_URL:jdbc:postgresql://localhost:5432/cadastro_corretora}
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD:postgres}
spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

As variáveis de ambiente usadas são:

| Variável       | Descrição                  |
| --------------- | ---------------------------- |
| `DB_URL`      | URL JDBC do banco PostgreSQL |
| `DB_USERNAME` | Usuário do banco            |
| `DB_PASSWORD` | Senha do banco               |

Exemplo de formato da `DB_URL`:

```text
jdbc:postgresql://HOST:5432/NOME_DO_BANCO
```

> **Importante:** credenciais reais não devem ser versionadas no repositório.

---

## Como rodar localmente

### Pré-requisitos

* Java 17 instalado;
* Gradle Wrapper disponível no projeto;
* PostgreSQL acessível;
* Variáveis de ambiente configuradas, caso seja usado banco remoto.

---

### Rodar a aplicação

No Windows:

```bash
.\gradlew.bat bootRun
```

No Linux, Mac ou Git Bash:

```bash
./gradlew bootRun
```

Quando a aplicação iniciar corretamente, será exibida uma mensagem semelhante a:

```text
Started CadastroCorretoraApiApplication
```

A API ficará disponível em:

```text
http://localhost:8080
```

---

## Exemplo de execução com variáveis de ambiente no PowerShell

```powershell
$env:DB_URL="jdbc:postgresql://HOST:5432/NOME_DO_BANCO"
$env:DB_USERNAME="USUARIO"
$env:DB_PASSWORD="SENHA"

.\gradlew.bat bootRun
```

---

## Docker e deploy

Este projeto segue o padrão do sistema distribuído com **Spring Boot + Docker + EC2**.

A aplicação deve ser empacotada em uma imagem Docker e publicada na EC2 por meio de GitHub Actions.

Arquivos esperados no repositório:

```text
Dockerfile
docker-compose.yml
.github/workflows/release.yml
.github/workflows/deploy.yml
```

O service/container deve seguir o mesmo nome do repositório:

```text
cadastro-corretora-api
```

Exemplo esperado no `docker-compose.yml`:

```yaml
services:
  cadastro-corretora-api:
    image: cadastro-corretora-api:${APP_VERSION}
    expose:
      - "8080"
    env_file:
      - .env
    restart: always
```

---

## Exposição via Nginx

A exposição pública da API é feita pelo repositório de infraestrutura `pna-infra`.

Depois que a API estiver publicada, deve ser adicionada uma rota no arquivo:

```text
nginx/nginx.conf
```

Bloco sugerido:

```nginx
location /cadastro-corretora-api/ {
    proxy_pass http://cadastro-corretora-api:8080/;
    proxy_set_header Host $host;
    proxy_set_header X-Real-IP $remote_addr;
    proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
    proxy_set_header X-Forwarded-Proto $scheme;
}
```

Com isso, a rota pública da API será:

```text
http://IP_DA_EC2/cadastro-corretora-api/v1/corretoras
```

---

## Status atual

* CRUD de corretoras implementado;
* Integração com PostgreSQL funcionando;
* Endpoints REST testados localmente;
* Validações básicas implementadas;
* Estrutura compatível com o padrão de microsserviços do projeto.

## Licença

Este projeto é educacional e faz parte da matéria de Sistemas Distribuídos do curso de Sistemas de Informação da USP.

## Autor

Desenvolvido como projeto académico na USP - Escola de Artes, Ciências e Humanidades (EACH)

---

**Última atualização**: 2026

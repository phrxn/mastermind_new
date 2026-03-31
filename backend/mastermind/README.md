# Mastermind API

Este repositório contém a API do projeto **Mastermind**.

![API Showroom](https://github.com/phrxn/phrxn/blob/master/mastermind/api_showroom.gif)

A aplicação foi desenvolvida em **Java**, utilizando o **Spring Framework**. A escolha por essa stack se deve ao fato de o Spring ser uma solução consolidada no mercado, amplamente utilizada e com um ecossistema robusto e em constante evolução.

## Tecnologias utilizadas

Principais projetos do ecossistema Spring:

- Spring Boot
- Spring Web
- Spring Security
- SpringDoc OpenAPI

Outros componentes:

- SLF4J (Logback)

Ferramentas adicionais:

- Maven como gerenciador de projeto
- Java JDK versão 21
  (**A escolha da versão 21 se deve ao fato de ser a versão LTS anterior à versão LTS atual (25)**)

---

## Escolhas técnicas

### Documentação da API

Para documentar a API, foi utilizado o Swagger.

Com ele, é possível visualizar todos os endpoints disponíveis, entender os contratos e testar as requisições diretamente pelo navegador.

Com a API em execução, acesse:
`http://localhost:8080/api/v1/swagger-ui/index.html`

### Autenticação com JWT

Foi adotado o uso de **JWT (JSON Web Token)** como mecanismo de autenticação, por ser uma abordagem segura e padrão de mercado para APIs.

Principais vantagens:

- Permite identificar quem está acessando o sistema
- Possibilita incluir informações no token, trafegando entre cliente e servidor
- Dispensa o uso de sessões no servidor, diferentemente de **Session + Cookies**
- Permite definir tempo de expiração, garantindo maior segurança

### Persistência

- Foi utilizada **JPA** em vez de JDBC, considerando que as queries não são complexas

### Segurança dos IDs

- Para as entidades que expõem identificadores ao cliente, foi criada a propriedade `uuid_publico`, evitando a exposição direta do ID interno

### Validações

Foi implementado um sistema de validação nas requisições, garantindo que os dados respeitem as regras de negócio antes do processamento

### Tratamento de erros padronizado

As respostas de erro seguem um padrão estruturado:

```json
{
  "status": XXX,
  "error": "mensagem de erro"
}
```

### Logs

Os logs de erro (exceções) são armazenados em arquivos de texto, separados por dia, com retenção máxima de 30 dias.

---

## Execução rápida

**Necessária apenas se você NÃO utilizar Docker**

### Ferramentas necessárias

- JDK versão 21
- Maven versão 3.9.9

Abra o terminal na raiz do projeto:
- Linux: utilize bash
- Windows: utilize **Git Bash**

### Linux

1. Execute:
```bash
chmod +x mvnw
```

2. Execute:
```bash
export MARIADB_ROOT_PASSWORD=XXXX MARIADB_DATABASE=XXXX MARIADB_USER=XXXX MARIADB_PASSWORD=XXXX MARIADB_HOST=XXXX MARIADB_PORT=XXXX JWT_SECRET=XXXX JWT_EXPIRATION_SECONDS=XXXX ; ./mvnw -f ./pom.xml spring-boot:run
```

### Windows

Execute:
```bash
export MARIADB_ROOT_PASSWORD=XXXX MARIADB_DATABASE=XXXX MARIADB_USER=XXXX MARIADB_PASSWORD=XXXX MARIADB_HOST=XXXX MARIADB_PORT=XXXX JWT_SECRET=XXXX JWT_EXPIRATION_SECONDS=XXXX ; ./mvnw.cmd -f ./pom.xml spring-boot:run
```

> [!IMPORTANT]
> Os valores `XXXX` devem ser preenchidos corretamente.
> A descrição de cada variável está no arquivo `.env` na raiz do projeto.

Se tudo estiver correto, o Spring Boot será iniciado com sucesso.

---

## Compilação

> [!NOTE]
> Necessário apenas se você quiser gerar o `.jar` da aplicação

No terminal, execute:

```bash
mvn clean package
```

Após a execução:

1. Será criada a pasta `target`
2. Dentro dela estará o arquivo `.jar`, com nome no formato:
   `mastermind-X.X.X.jar`

### Executando o `.jar`

Dentro da pasta `target`, execute:

```bash
export MARIADB_ROOT_PASSWORD=XXXX MARIADB_DATABASE=XXXX MARIADB_USER=XXXX MARIADB_PASSWORD=XXXX MARIADB_HOST=XXXX MARIADB_PORT=XXXX JWT_SECRET=XXXX JWT_EXPIRATION_SECONDS=XXXX ; java -jar mastermind-1.0.0.jar
```

# Documentação do Projeto Rinha de Backend

## Visão Geral

O projeto Rinha de Backend é uma aplicação Spring Boot que implementa um sistema bancário simples, permitindo o gerenciamento de clientes, contas bancárias e transações financeiras. A aplicação utiliza Java 21, Spring Boot, JPA/Hibernate e PostgreSQL como banco de dados.

## Estrutura do Projeto

### Tecnologias Utilizadas

- **Java 21**: Linguagem de programação
- **Spring Boot**: Framework para desenvolvimento de aplicações Java
- **Spring Data JPA**: Para persistência de dados
- **Hibernate ORM**: Framework ORM para mapeamento objeto-relacional
- **PostgreSQL**: Banco de dados relacional
- **ModelMapper**: Para mapeamento entre entidades e DTOs
- **Docker/Docker Compose**: Para containerização da aplicação

### Arquitetura

O projeto segue uma arquitetura em camadas:

1. **Controller**: Responsável por receber as requisições HTTP e direcioná-las para os serviços apropriados
2. **Service**: Contém a lógica de negócio da aplicação
3. **Repository**: Responsável pela persistência dos dados
4. **Model**: Representa as entidades do domínio
5. **DTO**: Objetos de transferência de dados entre as camadas
6. **Logic**: Contém regras de negócio específicas

## Modelos de Dados

### Cliente

```java
@Entity
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_Cliente;
    
    @Column(nullable = false)
    private String nome;
    
    @OneToOne(mappedBy = "cliente")
    private ContaBancaria conta;
    
    // Getters e Setters
}
```

### ContaBancaria

```java
@Entity
public class ContaBancaria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_ContaB;
    
    @OneToOne
    @JoinColumn(name = "id_Cliente")
    private Cliente cliente;
    
    @Column(nullable = false)
    private Integer saldo_Atual;
    
    @Column(nullable = false)
    private Integer limite_Da_Conta;
    
    @OneToMany(mappedBy = "conta")
    private List<ExtratoBancario> extrato;
    
    // Getters e Setters
}
```

### ExtratoBancario

```java
@Entity
public class ExtratoBancario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(nullable = false)
    private LocalDateTime data_Da_Transacao;
    
    @Column(nullable = false)
    private Integer valor_Da_Transacao;
    
    @Column(nullable = false)
    private String tipo_Transacao;
    
    @Column
    private String descricao;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_Conta")
    private ContaBancaria conta;
    
    // Getters e Setters
}
```

## APIs

### Cliente API

#### Endpoints

- **GET /clientes/{id}**: Busca um cliente pelo ID ✅ Implementado
- **GET /clientes**: Lista todos os clientes ✅ Implementado
- **POST /clientes**: Cria um novo cliente ✅ Implementado
- **POST /clientes/update/{id}**: Atualiza um cliente existente ✅ Implementado
- **DELETE /clientes/{id}**: Remove um cliente ✅ Implementado

### Conta API

#### Endpoints

- **GET /contas/{id}**: Busca uma conta pelo ID ⏳ Pendente
- **GET /contas**: Lista todas as contas ⏳ Pendente
- **POST /contas**: Cria uma nova conta ⏳ Pendente
- **PUT /contas/{id}**: Atualiza uma conta existente ⏳ Pendente
- **DELETE /contas/{id}**: Remove uma conta ⏳ Pendente
- **POST /contas/{id}/transacao/{tipo}**: Realiza uma transação (crédito ou débito) ⏳ Pendente
- **GET /contas/{id}/extrato**: Obtém o extrato de uma conta ⏳ Pendente

> **Nota**: A interface `ContaInterface` está definida, mas ainda não possui uma implementação concreta (`ContaControllerIMPL`).

## Regras de Negócio

### Transações

- **Crédito (tipo "c")**: Adiciona valor ao saldo da conta
- **Débito (tipo "d")**: Subtrai valor do saldo da conta

### Validações

- O valor da transação deve ser maior que zero
- A descrição da transação não pode exceder 10 caracteres
- O saldo da conta não pode ser menor que o limite negativo da conta
- Uma conta deve estar vinculada a um cliente
- O saldo inicial de uma conta não pode ser negativo

## Tratamento de Exceções

- **MyObjectNotFound**: Retorna status 404 quando um objeto não é encontrado
- **UnprocessableEntity**: Retorna status 422 quando uma operação não pode ser processada devido a regras de negócio

## Configuração do Banco de Dados

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/rinha_beck_end
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```

## Docker

O projeto inclui um arquivo `compose.yaml` para configuração do ambiente Docker:

```yaml
services:
  postgres:
    image: postgres
    environment:
      POSTGRES_PASSWORD: postgres
      POSTGRES_USER: postgres
      POSTGRES_DB: rinha_beck_end
    ports:
      - "5432:5432"
```

## Estado Atual do Projeto

### Componentes Implementados ✅

- **Modelos de Dados**: `Cliente`, `ContaBancaria`, `ExtratoBancario`
- **Repositórios**: `ClienteRepository`, `ContaRepository`, `ExtratoBRepository`
- **Serviços**: `ClienteService`, `ContaService`, `ExtratoService`
- **Lógica de Negócio**: `RegrasConta`, `Transacao`, interface `Operacoes`
- **Controllers**: `ClienteControllerIMPL` (implementação completa)
- **DTOs**: `ClienteDto`, `ContaBancariaDto`
- **Tratamento de Exceções**: `GlobalExceptions`, `MyObjectNotFound`, `UnprocessableEntity`

### Componentes Pendentes ⏳

- **Controllers**: `ContaControllerIMPL` (implementação da interface `ContaInterface`)
- **Testes**: Unitários e de integração
- **Documentação da API**: Swagger/SpringDoc
- **Segurança**: Autenticação e autorização

## Problemas Resolvidos

~~Anteriormente, havia um problema com o mapeamento OneToOne entre as entidades Cliente e ContaBancaria:~~

```
org.springframework.beans.factory.BeanCreationException: Error creating bean with name 'entityManagerFactory' defined in class path resource [org/springframework/boot/autoconfigure/orm/jpa/HibernateJpaConfiguration.class]: Referenced property not a (One|Many)ToOne: com.StudyProject.Rinha_de_BackEnd.models.Cliente.id_Cliente in mappedBy of com.StudyProject.Rinha_de_BackEnd.models.ContaBancaria.cliente
```

Este erro estava relacionado à configuração do relacionamento bidirecional entre Cliente e ContaBancaria e foi corrigido.

## Como Executar

1. Clone o repositório
2. Configure o banco de dados PostgreSQL ou use Docker:
   ```
   docker-compose up -d
   ```
3. Execute a aplicação:
   ```
   ./mvnw spring-boot:run
   ```

## Desenvolvimento

Para contribuir com o projeto:

1. Faça um fork do repositório
2. Crie uma branch para sua feature: `git checkout -b minha-feature`
3. Faça commit das suas alterações: `git commit -m 'Implementando minha feature'`
4. Envie para o repositório remoto: `git push origin minha-feature`
5. Crie um Pull Request

## Próximo teste

1. Testar transação por Débto. - Funcionando

## Pastas alteradas
ContaController - O método de Save foi retirada a verificação de saldo inicial menor que 0, por conta da transação por Débto
ExtratoDto
RegrasConta
Conta Service
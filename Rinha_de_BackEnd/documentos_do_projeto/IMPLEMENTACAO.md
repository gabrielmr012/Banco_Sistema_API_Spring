# Detalhes de Implementação - Rinha de Backend

## Estrutura de Pacotes

```
com.StudyProject.Rinha_de_BackEnd
├── controller
│   ├── interfaces
│   │   ├── ClienteController.java
│   │   └── ContaInterface.java
│   └── ClienteControllerIMPL.java
├── dtos
│   ├── ClienteDto.java
│   └── ContaBancariaDto.java
├── exceptions
│   ├── GlobalExceptions.java
│   ├── MyObjectNotFound.java
│   ├── StandardError.java
│   └── UnprocessableEntity.java
├── logics
│   ├── interfaces
│   │   └── Operacoes.java
│   ├── RegrasConta.java
│   └── Transacao.java
├── models
│   ├── Cliente.java
│   ├── ContaBancaria.java
│   └── ExtratoBancario.java
├── repositories
│   ├── ClienteRepository.java
│   ├── ContaRepository.java
│   └── ExtratoBRepository.java
├── services
│   ├── ClienteService.java
│   ├── ContaService.java
│   └── ExtratoService.java
└── RinhaDeBackEndApplication.java
```

## Fluxo de Dados

### Criação de Cliente

1. O cliente é criado através do endpoint `POST /clientes`
2. O `ClienteControllerIMPL` recebe a requisição e converte o `ClienteDto` para `Cliente` usando `ModelMapper`
3. O controller encaminha o objeto para o `ClienteService.save()`
4. O `ClienteService` valida se o cliente já existe e se já possui uma conta vinculada
5. Se o cliente não tiver uma conta associada, uma nova conta é criada automaticamente com saldo zero e limite de 1000
6. O cliente é salvo no banco de dados através do `ClienteRepository`
7. O controller retorna uma mensagem de sucesso

### Transações Bancárias

1. Uma transação é iniciada através do endpoint de transação
2. O `ContaService` recebe a requisição e identifica o tipo de transação (crédito ou débito)
3. A transação é encaminhada para o `RegrasConta` que contém a lógica de negócio
4. O `RegrasConta` valida a transação (valor, descrição, saldo disponível)
5. A classe `Transacao` realiza o cálculo do novo saldo
6. Um novo `ExtratoBancario` é criado para registrar a transação
7. O saldo da conta é atualizado e salvo no banco de dados

## Relacionamentos entre Entidades

### Cliente e ContaBancaria (OneToOne)

- Um cliente possui exatamente uma conta bancária
- Uma conta bancária pertence a exatamente um cliente
- O relacionamento é bidirecional, com a chave estrangeira na tabela ContaBancaria

```java
// Em Cliente.java
@OneToOne(mappedBy = "cliente")
private ContaBancaria conta;

// Em ContaBancaria.java
@OneToOne
@JoinColumn(name = "id_Cliente")
private Cliente cliente;
```

### ContaBancaria e ExtratoBancario (OneToMany)

- Uma conta bancária possui múltiplos extratos bancários
- Um extrato bancário pertence a exatamente uma conta bancária

```java
// Em ContaBancaria.java
@OneToMany(mappedBy = "conta")
private List<ExtratoBancario> extrato;

// Em ExtratoBancario.java
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "id_Conta")
private ContaBancaria conta;
```

## Validações e Regras de Negócio

### Validações de Conta

- Uma conta deve estar vinculada a um cliente
- O saldo inicial não pode ser negativo
- O saldo não pode ser menor que o limite negativo da conta

### Validações de Transação

- O valor da transação deve ser maior que zero
- A descrição não pode exceder 10 caracteres
- Para débitos, o saldo resultante não pode ser menor que o limite negativo da conta

## Tratamento de Exceções

O projeto utiliza um tratamento de exceções centralizado através da classe `GlobalExceptions`:

```java
@ControllerAdvice
public class GlobalExceptions {

    @ExceptionHandler(UnprocessableEntity.class)
    public ResponseEntity<StandardError> unprocessableError(UnprocessableEntity e, HttpServletRequest request){
        StandardError se = new StandardError(LocalDateTime.now(), HttpStatus.UNPROCESSABLE_ENTITY.value(), e.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(se);
    }

    @ExceptionHandler(MyObjectNotFound.class)
    public ResponseEntity<StandardError> objectNotFoundException(MyObjectNotFound e, HttpServletRequest request){
        StandardError se = new StandardError(LocalDateTime.now(), HttpStatus.NOT_FOUND.value(), e.getMessage(), request.getRequestURI());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(se);
    }
}
```

## DTOs

O projeto utiliza DTOs (Data Transfer Objects) para transferência de dados entre as camadas:

### ClienteDto

```java
public class ClienteDto {
    private String nome;
    private ContaBancaria conta;
    // Getters e Setters
}
```

### ContaBancariaDto

```java
public class ContaBancariaDto {
    private String nome_Cliente;
    private Integer saldo_Atual;
    private Integer limite_Da_Conta;
    // Getters e Setters
}
```

## Configuração do ModelMapper

O projeto utiliza o ModelMapper para mapeamento entre entidades e DTOs:

```java
@Configuration
public class ModelMapperConfig {
    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();
        modelMapper.getConfiguration().setSkipNullEnabled(true);
        return modelMapper;
    }
}
```

## Problemas Resolvidos

### Problema de Mapeamento OneToOne

~~Anteriormente, havia um problema com o mapeamento OneToOne entre Cliente e ContaBancaria:~~

```
org.springframework.beans.factory.BeanCreationException: Error creating bean with name 'entityManagerFactory' defined in class path resource [org/springframework/boot/autoconfigure/orm/jpa/HibernateJpaConfiguration.class]: Referenced property not a (One|Many)ToOne: com.StudyProject.Rinha_de_BackEnd.models.Cliente.id_Cliente in mappedBy of com.StudyProject.Rinha_de_BackEnd.models.ContaBancaria.cliente
```

#### Solução Implementada

O problema estava no mapeamento bidirecional. O atributo `mappedBy` deve referenciar o nome do atributo na classe relacionada, não o nome da coluna. A correção foi implementada:

```java
// Em ContaBancaria.java
@OneToOne
@JoinColumn(name = "id_Cliente")
private Cliente cliente;

// Em Cliente.java
@OneToOne(mappedBy = "cliente") // Referencia o atributo na classe ContaBancaria
private ContaBancaria conta;
```

Esta correção foi aplicada e o projeto agora compila e executa sem erros relacionados ao mapeamento OneToOne.

## Melhorias Futuras

1. **Implementação do ContaControllerIMPL** (prioridade alta): Atualmente, a interface `ContaInterface` está definida, mas não há uma implementação concreta.**(corrigido)**

2. ~~**Completar os métodos no ClienteControllerIMPL**: Os métodos `save`, `update` e `delete` estão retornando `null`.~~ ✅ **Concluído**: O `ClienteControllerIMPL` agora está completamente implementado com todos os métodos funcionais.

3. **Testes Unitários e de Integração**: Adicionar testes para garantir o funcionamento correto da aplicação.

4. **Documentação da API**: Implementar Swagger ou SpringDoc para documentação automática da API.

5. **Segurança**: Adicionar autenticação e autorização para proteger os endpoints.

6. **Paginação**: Implementar paginação para endpoints que retornam listas.

7. **Validação de Entrada**: Utilizar Bean Validation para validar os dados de entrada.

8. **Logging**: Implementar um sistema de logging mais robusto.

9. **Monitoramento**: Adicionar métricas e monitoramento com Spring Actuator.

10. **Cache**: Implementar cache para melhorar o desempenho.
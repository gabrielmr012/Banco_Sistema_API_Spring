# Arquitetura do Projeto Rinha de Backend

## Diagrama de Componentes

```
+----------------+     +----------------+     +----------------+
|   Controller   |---->|    Service     |---->|   Repository   |
+----------------+     +----------------+     +----------------+
        |                     |                      |
        v                     v                      v
+----------------+     +----------------+     +----------------+
|      DTO      |<--->|     Model      |<--->|   Database     |
+----------------+     +----------------+     +----------------+
                              |
                              v
                       +----------------+
                       |     Logic      |
                       +----------------+
```

## Fluxo de Dados

### Fluxo de Criação de Cliente

1. O cliente envia uma requisição HTTP POST para `/clientes`
2. O `ClienteControllerIMPL` recebe a requisição
3. O controller converte o payload para `ClienteDto` usando `ModelMapper`
4. O controller chama o método `save` do `ClienteService`
5. O `ClienteService` valida se o cliente já existe
6. Se o cliente não existir, o serviço cria uma nova instância de `Cliente`
7. Se o cliente não tiver uma conta associada, o serviço cria uma nova `ContaBancaria`
8. O cliente é salvo no banco de dados através do `ClienteRepository`
9. O controller converte o cliente salvo para DTO e retorna como resposta

### Fluxo de Transação Bancária

1. O cliente envia uma requisição HTTP POST para `/contas/{id}/transacao/{tipo}`
2. O controller recebe a requisição e extrai o ID da conta e o tipo de transação
3. O controller chama o método `transacao_Por_Tipo` do `ContaService`
4. O `ContaService` valida se a conta existe
5. O serviço identifica o tipo de transação (crédito ou débito)
6. O serviço chama o método apropriado do `RegrasConta`
7. O `RegrasConta` valida a transação (valor, descrição, saldo disponível)
8. A classe `Transacao` realiza o cálculo do novo saldo
9. Um novo `ExtratoBancario` é criado para registrar a transação
10. O saldo da conta é atualizado e salvo no banco de dados
11. O controller retorna a resposta com o status da transação

## Padrões de Projeto Utilizados

### Padrão Repository

O projeto utiliza o padrão Repository através do Spring Data JPA para abstrair o acesso ao banco de dados:

```java
public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
}

public interface ContaRepository extends JpaRepository<ContaBancaria, Integer> {
}

public interface ExtratoBRepository extends JpaRepository<ExtratoBancario, Integer> {
    @Query("SELECT e FROM ExtratoBancario e WHERE e.conta.id_ContaB = :contaId")
    List<ExtratoBancario> findByContaId(@Param("contaId") Integer contaId);
}
```

### Padrão Service

O projeto utiliza o padrão Service para encapsular a lógica de negócio:

```java
@Service
public class ClienteService {
    // Implementação
}

@Service
public class ContaService {
    // Implementação
}

@Service
public class ExtratoService {
    // Implementação
}
```

### Padrão DTO (Data Transfer Object)

O projeto utiliza DTOs para transferência de dados entre as camadas:

```java
public class ClienteDto {
    private String nome;
    private ContaBancaria conta;
    // Getters e Setters
}

public class ContaBancariaDto {
    private String nome_Cliente;
    private Integer saldo_Atual;
    private Integer limite_Da_Conta;
    // Getters e Setters
}
```

### Padrão Interface

O projeto utiliza interfaces para definir contratos:

```java
public interface ClienteController {
    ResponseEntity<ClienteDto> findById(@PathVariable Integer id);
    ResponseEntity<List<ClienteDto>> findAll();
    ResponseEntity<String> save(@RequestBody ClienteDto clienteDto);
    ResponseEntity<ClienteDto> update(@PathVariable Integer id, @RequestBody ClienteDto clienteDto);
    ResponseEntity<String> delete(@PathVariable Integer id);
}

// Implementação completa em ClienteControllerIMPL.java

public interface ContaInterface {
    ResponseEntity<ContaBancariaDto> findById(@PathVariable Integer id);
    ResponseEntity<List<ContaBancariaDto>> listaDeConta();
    ResponseEntity<ContaBancariaDto> save(@RequestBody ContaBancariaDto contaBancariaDto);
    ResponseEntity<ContaBancariaDto> update(@PathVariable Integer id, @RequestBody ContaBancariaDto contaBancariaDto);
    ResponseEntity<Void> delete(@PathVariable Integer id);
    ResponseEntity<ContaBancariaDto> transacao_Por_Tipo(@PathVariable Integer id, @PathVariable String tipo, @RequestBody Map<String, Object> transacao);
    ResponseEntity<List<ExtratoBancario>> lista_Extrato_Conta(@PathVariable Integer id);
}

public interface Operacoes {
    Integer transacao_C_Depositar(Integer saldo_Atual, Integer valor);
    Integer transacao_D_Saque(Integer saldo_Atual, Integer valor);
}
```

## Estratégia de Tratamento de Exceções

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

## Considerações de Desempenho

### Lazy Loading

O projeto utiliza Lazy Loading para relacionamentos que podem retornar muitos registros:

```java
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "id_Conta")
private ContaBancaria conta;
```

### Consultas Otimizadas

O projeto utiliza consultas JPQL otimizadas para buscar dados específicos:

```java
@Query("SELECT e FROM ExtratoBancario e WHERE e.conta.id_ContaB = :contaId")
List<ExtratoBancario> findByContaId(@Param("contaId") Integer contaId);
```

## Considerações de Segurança

Atualmente, o projeto não implementa mecanismos de segurança como autenticação e autorização. Em um ambiente de produção, seria recomendável adicionar:

1. **Spring Security**: Para autenticação e autorização
2. **JWT**: Para tokens de autenticação
3. **HTTPS**: Para comunicação segura
4. **Validação de entrada**: Para prevenir injeção de SQL e outros ataques

## Escalabilidade

Para tornar o projeto mais escalável, algumas considerações seriam:

1. **Cache**: Implementar cache para operações frequentes
2. **Paginação**: Implementar paginação para endpoints que retornam listas
3. **Microserviços**: Dividir a aplicação em microserviços
4. **Balanceamento de carga**: Implementar balanceamento de carga
5. **Banco de dados distribuído**: Utilizar um banco de dados distribuído

## Monitoramento

Para monitorar a aplicação, seria recomendável adicionar:

1. **Spring Actuator**: Para monitoramento de saúde e métricas
2. **Prometheus**: Para coleta de métricas
3. **Grafana**: Para visualização de métricas
4. **ELK Stack**: Para centralização de logs

## Testes

Para garantir a qualidade do código, seria recomendável adicionar:

1. **Testes unitários**: Para testar componentes isoladamente
2. **Testes de integração**: Para testar a integração entre componentes
3. **Testes de API**: Para testar os endpoints da API
4. **Testes de carga**: Para testar o desempenho da aplicação

## Conclusão

O projeto Rinha de Backend segue boas práticas de desenvolvimento, utilizando padrões de projeto e arquitetura em camadas. No entanto, há oportunidades de melhoria em termos de segurança, escalabilidade, monitoramento e testes.

## Melhorias Futuras

- **Implementação do ContaControllerIMPL** (prioridade alta): Criar a implementação concreta da interface ContaInterface para disponibilizar os endpoints de conta bancária.
- ~~**Completar os métodos no ClienteControllerIMPL**: Os métodos `save`, `update` e `delete` estão retornando `null`.~~ ✅ **Concluído**: O `ClienteControllerIMPL` agora está completamente implementado com todos os métodos funcionais.
- **Testes**: Adicionar testes unitários e de integração para garantir a qualidade do código.
- **Documentação da API**: Implementar Swagger ou SpringDoc para facilitar o uso da API.
- **Segurança**: Adicionar autenticação e autorização para proteger os endpoints.
- **Monitoramento**: Implementar métricas e logging para melhor observabilidade.
- ~~**Correção do mapeamento OneToOne**: Resolver o problema conhecido com o mapeamento entre Cliente e ContaBancaria.~~ ✅ **Resolvido**: O problema no mapeamento bidirecional entre Cliente e ContaBancaria foi corrigido.
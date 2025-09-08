#### Dados importantes 
#### Nome do Banco de Dados - rinha_beck_end

#### Tabela Cliente

- id_Cliente - (Primary_key)
- nome 

#### Erro atual: 

org.springframework.beans.factory.BeanCreationException: Error creating bean with name 'entityManagerFactory' defined in class path resource [org/springframework/boot/autoconfigure/orm/jpa/HibernateJpaConfiguration.class]: Referenced property not a (One|Many)ToOne: com.StudyProject.Rinha_de_BackEnd.models.Cliente.id_Cliente in mappedBy of com.StudyProject.Rinha_de_BackEnd.models.ContaBancaria.cliente

o problema vem do mapeamento das entidades cliente e conta
    - entender melhor o erro e como funciona o mapeamento oneTOone
    - entender mehlor como fica o relacionamento entre elas e no banco 

#### Criação da chave estrangeira na tabela Conta ->

 - A lógica de criar uma chave estrangeira é 
    - ela é a relação com a outra tabela 
    - pra declarar uma chave estrangeira usamos uma CONSTRAINT 
    - criamos um campo na tabela, dedpois colocamos a CONSTRAINT/RESTRIÇÃO logo depois, 
          CONSTRAINT fk_conta_cliente 
            FOREIGN KEY (_cliente) 
            REFERENCES clientes(id_cliente) 
            ON DELETE CASCADE

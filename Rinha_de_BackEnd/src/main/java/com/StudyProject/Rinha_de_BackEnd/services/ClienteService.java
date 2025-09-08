package com.StudyProject.Rinha_de_BackEnd.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StudyProject.Rinha_de_BackEnd.dtos.ClienteDto;
import com.StudyProject.Rinha_de_BackEnd.dtos.ContaBancariaDto;
import com.StudyProject.Rinha_de_BackEnd.exceptions.MyObjectNotFound;
import com.StudyProject.Rinha_de_BackEnd.exceptions.UnprocessableEntity;
import com.StudyProject.Rinha_de_BackEnd.models.Clientes;
import com.StudyProject.Rinha_de_BackEnd.models.ContaBancaria;
import com.StudyProject.Rinha_de_BackEnd.repositories.ClienteRepository;



@Service
public class ClienteService{

    @Autowired
    private ContaService contaService;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ModelMapper modelMapper;

    public Clientes findById(Integer id){//funcionando
        Clientes cliente = clienteRepository.findById(id).orElseThrow(()-> new MyObjectNotFound("Cliente não encontrado!", id));
        return cliente;
    }

    public List<ClienteDto> findAll(){//funcionando
        List<Clientes> lista_De_Clientes = clienteRepository.findAll();
        List<ClienteDto> lista_Final_Cliente = new ArrayList<>();
        //é so eu pegar a conta dele e transformar em dto
        
        for(Clientes cliente : lista_De_Clientes){
            ContaBancaria conta = cliente.getConta();
            ContaBancariaDto contaDto = conta != null ? new ContaBancariaDto(conta) : null;

            ClienteDto clienteDto = modelMapper.map(cliente, ClienteDto.class);
            clienteDto.setConta(contaDto);

            lista_Final_Cliente.add(clienteDto);
        }

        return lista_Final_Cliente;
    }
    
    public Clientes save(Clientes cliente){//funcionando
        clienteRepository.save(cliente);
        return cliente;
    }


    public Clientes update(Integer id, Clientes cliente){//funcionando
        Clientes clienteExistente = findById(id);
            
            if(cliente.getNome() != null && !cliente.getNome().equals(clienteExistente.getNome())){
                clienteExistente.setNome(cliente.getNome());
            }
            //se o id da conta nova for diferente da conta existente, lança uma excessão
            if(cliente.getConta() != null && comparar_contas(cliente.getConta(), clienteExistente.getConta())){
                clienteExistente.setConta(cliente.getConta());
            }

        clienteRepository.save(clienteExistente);
        return clienteExistente;
    }

    public void delete(Integer id_Do_Cliente){//testar
        Clientes cliente = findById(id_Do_Cliente);
        ContaBancaria conta = cliente.getConta();
            if(conta != null){
                Integer id = conta.getIdContaB();
                contaService.delete(id);
            }
            clienteRepository.deleteById(cliente.getId_Cliente());       
        }

        public Boolean comparar_contas(ContaBancaria contaNova, ContaBancaria contaExistente){
            
            if(!Objects.equals(contaNova.getIdContaB(), contaExistente.getIdContaB())){
                throw new UnprocessableEntity("O id da conta não pode ser diferente do id da conta vinculada ao cliente!\n" + "Se deseja vincular outra conta à esse cliente, delete a conta antiga");
            }

            if(!Objects.equals(contaNova.getLimite_Da_Conta(), contaExistente.getLimite_Da_Conta()) || 
                    !Objects.equals(contaNova.getSaldo_Atual(), contaExistente.getSaldo_Atual())){
                return true;
            }

            return false;
        }

        public ContaBancariaDto preencherContaDto(Clientes cliente){
            ContaBancariaDto contaDto = new ContaBancariaDto(cliente.getConta());
            return contaDto;
        }


    
}

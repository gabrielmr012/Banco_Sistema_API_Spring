package com.StudyProject.Rinha_de_BackEnd.controller;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.StudyProject.Rinha_de_BackEnd.controller.interfaces.ClienteController;
import com.StudyProject.Rinha_de_BackEnd.dtos.ClienteDto;
import com.StudyProject.Rinha_de_BackEnd.models.Clientes;
import com.StudyProject.Rinha_de_BackEnd.services.ClienteService;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;




@RestController
@RequestMapping("/clientes")
public class ClienteControllerIMPL implements ClienteController {

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private ModelMapper modelMapper;


    @GetMapping("/{id}")
    public ResponseEntity<ClienteDto> findById(@PathVariable Integer id){
        Clientes cliente = clienteService.findById(id);
        ClienteDto clienteDto = modelMapper.map(cliente, ClienteDto.class);
        clienteDto.setConta(clienteService.preencherContaDto(cliente));
        return ResponseEntity.ok().body(clienteDto);
    }

    @GetMapping
    public ResponseEntity<List<ClienteDto>> findAll(){
        //List<Clientes> lista_De_Clientes = clienteService.findAll();
        //List<ClienteDto> lista_De_ClientesDto = new ArrayList<>();
        List<ClienteDto> lista_De_ClientesDto = clienteService.findAll();

        //for(Clientes cliente : lista_De_Clientes){
            //lista_De_ClientesDto.add(modelMapper.map(cliente, ClienteDto.class));
        //}

        return ResponseEntity.ok().body(lista_De_ClientesDto);
    }
    
    @PostMapping
    public ResponseEntity<String> save(@RequestBody Clientes cliente){
        clienteService.save(cliente);
        return ResponseEntity.ok().body("Cliente cadastrado com sucesso!");
    }

    @PostMapping("/update/{id}")
    public ResponseEntity<ClienteDto> update(@PathVariable Integer id, @RequestBody Clientes cliente){
        cliente = clienteService.update(id, cliente);
        return ResponseEntity.ok().body(modelMapper.map(cliente, ClienteDto.class));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Integer id){
        clienteService.delete(id);
        return ResponseEntity.ok().body("Cliente deletado com sucesso!");
    }


}

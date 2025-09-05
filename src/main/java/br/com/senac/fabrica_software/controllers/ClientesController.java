package br.com.senac.fabrica_software.controllers;

import br.com.senac.fabrica_software.controllers.dtos.ClientesRequestDTO;
import br.com.senac.fabrica_software.modelo.Clientes;
import br.com.senac.fabrica_software.services.ClientesService;
import br.com.senac.fabrica_software.utils.ResponseUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/clientes")
public class ClientesController {

    @Autowired
    private ClientesService clientesService;

    @GetMapping("/listar")
    public ResponseEntity<List<Clientes>> listarTodos(){
        return ResponseEntity.ok(clientesService.listarTodos());
    }

    @PostMapping("/criar")
    public ResponseEntity<Clientes> criar(@RequestBody ClientesRequestDTO clientes){
        try{
            return ResponseEntity.ok(clientesService.criar(clientes));
        } catch (Exception e){
            e.printStackTrace();
            return ResponseEntity.badRequest().body(null);
        }
    }

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<Clientes> atualizar (@PathVariable Long id, @RequestBody ClientesRequestDTO clientes){
        try{
            return ResponseEntity.ok(clientesService.atualizar(id, clientes));
        } catch (Exception e){
            return ResponseEntity.badRequest().body(null);
        }
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id){
        try{
            clientesService.deletar(id);
            return ResponseEntity.ok(null);
        } catch (Exception e){
            e.printStackTrace();
            return ResponseEntity.badRequest().body(ResponseUtil.response(e.getMessage()));
        }
    }
}

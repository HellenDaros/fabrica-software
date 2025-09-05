package br.com.senac.fabrica_software.services;

import br.com.senac.fabrica_software.controllers.dtos.ClientesRequestDTO;
import br.com.senac.fabrica_software.modelo.Clientes;
import br.com.senac.fabrica_software.repositorios.ClientesRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientesService {

    @Autowired
    private ClientesRepositorio clientesRepositorio;

    public List<Clientes> listarTodos(){
        return clientesRepositorio.findAll();
    }

    public Clientes criar(ClientesRequestDTO clientes){
        Clientes clientesPersist = new Clientes();
        clientesPersist.setDocumento(clientes.getDocumento());
        clientesPersist.setNome(clientes.getNome());
        clientesPersist.setSobrenome(clientes.getSobrenome());
        clientesPersist.setEmail(clientes.getEmail());
        clientesPersist.setIdade(clientes.getIdade());
        clientesPersist.setSexo(clientes.getSexo());
        clientesPersist.setDataNascimento(clientes.getDataNascimento());
        clientesPersist.setDdd(clientes.getDdd());
        clientesPersist.setTelefone(clientes.getTelefone());


        return clientesRepositorio.save(clientesPersist);

    }

    public Clientes atualizar(Long id, ClientesRequestDTO clientes) throws Exception{
        if (clientesRepositorio.existsById(id) == false){
            throw new Exception("Registro não encontrado");
        }
        Clientes clientesPersist = new Clientes();
        clientesPersist.setDocumento(clientes.getDocumento());
        clientesPersist.setNome(clientes.getNome());
        clientesPersist.setSobrenome(clientes.getSobrenome());
        clientesPersist.setEmail(clientes.getEmail());
        clientesPersist.setIdade(clientes.getIdade());
        clientesPersist.setSexo(clientes.getSexo());
        clientesPersist.setDataNascimento(clientes.getDataNascimento());
        clientesPersist.setDdd(clientes.getDdd());
        clientesPersist.setTelefone(clientes.getTelefone());
        clientesPersist.setId(id);

        return clientesRepositorio.save(clientesPersist);

    }

    public void deletar(Long id) throws RuntimeException{
        if (!clientesRepositorio.existsById(id)){
            throw new RuntimeException("Registro não encontrado");
        }
        clientesRepositorio.deleteById(id);
    }
}

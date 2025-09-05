package br.com.senac.fabrica_software.repositorios;

import br.com.senac.fabrica_software.modelo.Clientes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientesRepositorio extends JpaRepository<Clientes, Long> {

}

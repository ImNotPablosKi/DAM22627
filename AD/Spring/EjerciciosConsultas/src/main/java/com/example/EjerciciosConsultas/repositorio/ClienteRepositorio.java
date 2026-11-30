package com.example.EjerciciosConsultas.repositorio;

import com.example.EjerciciosConsultas.modelo.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClienteRepositorio extends JpaRepository<Cliente, Long> {

    List<Cliente> findDistinctByCochesColorIgnoreCase(String color);

    List<Cliente> findDistinctByCochesPrecioGreaterThan(int precio);

    @Query("SELECT c FROM Cliente c ORDER BY SIZE(c.coches) DESC LIMIT 1")
    Cliente clienteConMasCoches();

    @Query("SELECT c.cliente FROM Coche c WHERE c.matricula = :matricula")
    Cliente findClienteByMatricula(@Param("matricula") String matricula);

    @Query("SELECT r.coche.cliente FROM Revision r WHERE r.codigo = :codigoRevision")
    Cliente findClienteByRevision(@Param("codigoRevision") String codigoRevision);
}

package com.computador.backend.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.computador.backend.Model.Computador;

public interface ComputadorRepository extends JpaRepository<Computador, Long> {
    List<Computador> findById(Computador id);
}

package com.computador.backend.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.computador.backend.Model.Computador;
//import com.computador.backend.Model.Periferico;
import com.computador.backend.Repository.ComputadorRepository;

@RestController
class Controller {

    private ComputadorRepository repository;

    void ComputadorController(ComputadorRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/Computador")
    List<Computador> all() {
        return repository.findAll();
    }

    @PostMapping("/Computador")
    Computador newComputador(@RequestBody Computador newComputador) {
        return repository.save(newComputador);
    }

//    @PostMapping("/Periferico")
//    Computador newPeriferico(@RequestBody Periferico newPeriferico) {
//        return repository.save(newPeriferico(newPeriferico));
//    }

    @GetMapping("/Computador/{id}")
    Optional<Computador> one(@PathVariable Long id) {

        return repository.findById(id);
    }

    @PutMapping("/Computador/{id}")
    Computador replaceComputador(@RequestBody Computador newComputador, @PathVariable Long id) {

        return repository.findById(id)
                .map(Computador -> {
                    Computador.setNome(newComputador.getNome());
                    Computador.setCor(newComputador.getCor());
                    return repository.save(Computador);
                })
                .orElseGet(() -> {
                    return repository.save(newComputador);
                });
    }

    @DeleteMapping("/Computador/{id}")
    void deleteComputador(@PathVariable Long id) {
        repository.deleteById(id);
    }

}

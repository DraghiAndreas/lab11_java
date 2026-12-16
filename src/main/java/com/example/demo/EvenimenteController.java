package com.example.demo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EvenimenteController {

    @Autowired
    EvenimentRepository repository;

    @GetMapping("jpa/evenimente")
    public List<Eveniment> findAll() {
        return repository.findAll();
    }

    @GetMapping("jpa/evenimente/locatie/{locatie}")
    public List<Eveniment> findByLocatie(@PathVariable String locatie) {
        return repository.findByLocatie(locatie);
    }

    @GetMapping("jpa/evenimente/data/{data}")
    public List<Eveniment> findByData(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data) {
        return repository.findByData(data);
    }

    @PostMapping("jpa/evenimente")
    public Eveniment saveEveniment(@RequestBody Eveniment eveniment) {
        return repository.save(eveniment);
    }

    @PutMapping("jpa/evenimente")
    public Eveniment updateEveniment(@RequestBody Eveniment eveniment) {
        if (eveniment.getId() == null || !repository.existsById(eveniment.getId()))
            throw new EvenimentNotFoundException("Evenimentul cu id-ul " + eveniment.getId() + " nu a fost gasit");
        return repository.save(eveniment);
    }

    @DeleteMapping("jpa/evenimente/id/{id}")
    public String deleteById(@PathVariable long id) {
        if (!repository.existsById(id))
            return "Evenimentul cu id-ul " + id + " nu a fost gasit";
        repository.deleteById(id);
        return "Evenimentul cu id-ul " + id + " a fost sters";
    }
}

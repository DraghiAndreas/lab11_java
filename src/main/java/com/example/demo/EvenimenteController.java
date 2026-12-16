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

    // 1) toate evenimentele
    @GetMapping("jpa/evenimente")
    public List<Eveniment> findAll() {
        return repository.findAll();
    }

    // 2) evenimentele dintr-o locatie
    @GetMapping("jpa/evenimente/locatie/{locatie}")
    public List<Eveniment> findByLocatie(@PathVariable String locatie) {
        return repository.findByLocatie(locatie);
    }

    // 3) evenimentele dintr-o data (format yyyy-MM-dd)
    @GetMapping("jpa/evenimente/data/{data}")
    public List<Eveniment> findByData(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data) {
        return repository.findByData(data);
    }

    // 4) adaugare eveniment
    @PostMapping("jpa/evenimente")
    public Eveniment saveEveniment(@RequestBody Eveniment eveniment) {
        eveniment.setId(null); // id-ul se genereaza in baza de date
        return repository.save(eveniment);
    }

    // 5) actualizare eveniment (id-ul se gaseste in corpul cererii)
    @PutMapping("jpa/evenimente")
    public Eveniment updateEveniment(@RequestBody Eveniment eveniment) {
        if (eveniment.getId() == null || !repository.existsById(eveniment.getId()))
            throw new EvenimentNotFoundException("Evenimentul cu id-ul " + eveniment.getId() + " nu a fost gasit");
        return repository.save(eveniment);
    }

    // 6) stergere eveniment dupa id
    @DeleteMapping("jpa/evenimente/id/{id}")
    public void deleteById(@PathVariable long id) {
        if (!repository.existsById(id))
            throw new EvenimentNotFoundException("Evenimentul cu id-ul " + id + " nu a fost gasit");
        repository.deleteById(id);
    }
}

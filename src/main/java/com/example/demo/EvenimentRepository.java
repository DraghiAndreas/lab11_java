package com.example.demo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EvenimentRepository extends JpaRepository<Eveniment, Long> {

    List<Eveniment> findByLocatie(String locatie);

    List<Eveniment> findByData(LocalDate data);
}

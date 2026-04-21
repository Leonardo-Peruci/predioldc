package com.predio.luizdecamoes.repository;

import com.predio.luizdecamoes.entities.Carros;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarrosRepository extends JpaRepository<Carros, Long> {
    List<Carros> findByApt(int apt);
}

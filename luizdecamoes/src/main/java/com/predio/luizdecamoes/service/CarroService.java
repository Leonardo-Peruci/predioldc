package com.predio.luizdecamoes.service;

import com.predio.luizdecamoes.repository.CarrosRepository;
import com.predio.luizdecamoes.entities.Carros;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarroService {
    private CarrosRepository carrosRepository;

    @Autowired
    public CarroService(CarrosRepository carroRepository) {
        carrosRepository = carroRepository;
    }

    public List<Carros> findAll() {
        return carrosRepository.findAll();
    }

    public Carros findById(Long id) {
        Optional<Carros> result = carrosRepository.findById(id);

        Carros carro = null;

        if (result.isPresent()) {
            carro = result.get();
        }
        else {
            // we didn't find the employee
            throw new RuntimeException("Carro não encontrado: " + id);
        }

        return carro;
    }

    public Carros save(Carros carro) {
        return carrosRepository.save(carro);
    }

    public void deleteById(Long id) {
        carrosRepository.deleteById(id);
    }
}

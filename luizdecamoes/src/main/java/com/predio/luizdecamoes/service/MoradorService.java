package com.predio.luizdecamoes.service;

import com.predio.luizdecamoes.repository.CarrosRepository;
import com.predio.luizdecamoes.repository.MoradoresRepository;
import com.predio.luizdecamoes.entities.Carros;
import com.predio.luizdecamoes.entities.Moradores;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MoradorService {
    private MoradoresRepository moradoresRepository;
    private CarrosRepository carrosRepository;

    @Autowired
    public MoradorService(MoradoresRepository moradorRepository, CarrosRepository carroRepository) {
        moradoresRepository = moradorRepository;
        carrosRepository = carroRepository;
    }

    public List<Moradores> findAll() {
        return moradoresRepository.findAll();
    }

    public Moradores findById(Long id) {
        Optional<Moradores> result = moradoresRepository.findById(id);

        Moradores morador = null;

        if (result.isPresent()) {
            morador = result.get();
        }
        else {
            // we didn't find the employee
            throw new RuntimeException("Morador não encontrado: " + id);
        }

        return morador;
    }

    public Moradores save(Moradores morador) {
        return moradoresRepository.save(morador);
    }

    public void deleteById(Long id) {
        moradoresRepository.deleteById(id);
    }

    public List<Carros> buscarCarroPorApt(Long idCarro){
        Optional<Moradores> moradores = moradoresRepository.findById(idCarro);
        return carrosRepository.findByApt(moradores.get().getApt());
    }

    @Transactional
    public void addCarro(Long idMorador, Long idCarro) {
        Optional<Moradores> moradores = moradoresRepository.findById(idMorador);
        Optional<Carros> carros = carrosRepository.findById(idCarro);
        if (moradores.isPresent() && carros.isPresent()) {
            Moradores morador = moradores.get();
            Carros carro = carros.get();
            morador.addCarros(carro);
        }
        if (moradores.get().getApt() != carros.get().getApt()) {
            throw new RuntimeException("Carro não pertence ao mesmo apartamento");
        }
    }
}

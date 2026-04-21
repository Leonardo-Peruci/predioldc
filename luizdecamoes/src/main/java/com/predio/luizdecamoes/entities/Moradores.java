package com.predio.luizdecamoes.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.*;

@Getter
@Setter
@Entity(name = "moradores")
public class Moradores {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idmoradores", nullable = false, unique = true)
    private Long idMoradores;
    @Column(name = "nome")
    private String nome;
    @Column(name = "apt")
    private int apt;
    @Column(name = "telefone")
    private int telefone;
    @Column(name = "dataentrada")
    private String dataEntrada;
    @Column(name = "datasaida")
    private String dataSaida;
    @ManyToMany(fetch = FetchType.LAZY,
            cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH},
            mappedBy = "moradores")
    private List<Carros> carros;
    public void addCarros(Carros carro){
        if(carros == null){
            carros = new ArrayList<>();
        }
        carros.add(carro);
        carro.addMoradores(this);
    }

    @Override
    public String toString() {
        return "Moradores{" +
                "dataSaida=" + dataSaida +
                ", dataEntrada=" + dataEntrada +
                ", telefone=" + telefone +
                ", apt=" + apt +
                ", nome='" + nome + '\'' +
                ", idMoradores=" + idMoradores +
                '}';
    }
}

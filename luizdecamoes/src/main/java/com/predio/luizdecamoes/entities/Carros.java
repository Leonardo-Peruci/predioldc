package com.predio.luizdecamoes.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@Entity(name = "carros")
public class Carros {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idcarros", nullable = false, unique = true)
    private Long idCarros;
    @Column(name = "modelo", nullable = false)
    private String modelo;
    @Column(name = "marca", nullable = false)
    private String marca;
    @Column(name = "cor", nullable = false)
    private String cor;
    @Column(name = "placa", nullable = false)
    private String placa;
    @Column(name = "apt", nullable = false)
    private int apt;
    @ManyToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.DETACH, CascadeType.REFRESH})
    @JoinTable(name = "moradores_carros", joinColumns = @JoinColumn(name = "idcarros"), inverseJoinColumns = @JoinColumn(name = "idmoradores"))
    @JsonIgnore
    private List<Moradores> moradores;
    public void addMoradores(Moradores morador){
        if(moradores == null){
            moradores = new ArrayList<>();
        }
        moradores.add(morador);
    }
}

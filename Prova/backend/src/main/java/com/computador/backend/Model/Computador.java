package com.computador.backend.Model;

import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Computador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String cor;
    private int dataFabricacao;

    public Computador() {
    }

    @Column(name = "ComputadorId")
    private Long ComputadorId;

    @Column(name = "ComputadorNome")
    private String ComputadorNome;

    @OneToMany(mappedBy = "Computador", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Periferico> perifericos;

    public Computador(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public int getDataFabricacao() {
        return dataFabricacao;
    }

    public void setDataFabricacao(int dataFabricacao) {
        this.dataFabricacao = dataFabricacao;
    }

}

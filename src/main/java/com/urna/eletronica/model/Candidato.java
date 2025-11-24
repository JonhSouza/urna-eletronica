package com.urna.eletronica.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Candidato {

    @Id
    private Integer numero;

    private String nomeProfessor; // O Candidato
    private String nomeVice;      // O Vice
    private String fotoUrl;

    // Construtor padrão
    public Candidato() {}

    // Getters e Setters
    public Integer getNumero() { return numero; }
    public void setNumero(Integer numero) { this.numero = numero; }

    public String getNomeProfessor() { return nomeProfessor; }
    public void setNomeProfessor(String nomeProfessor) { this.nomeProfessor = nomeProfessor; }

    public String getNomeVice() { return nomeVice; }
    public void setNomeVice(String nomeVice) { this.nomeVice = nomeVice; }

    public String getFotoUrl() { return fotoUrl; }
    public void setFotoUrl(String fotoUrl) { this.fotoUrl = fotoUrl; }
}
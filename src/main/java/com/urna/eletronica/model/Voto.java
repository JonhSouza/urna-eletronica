package com.urna.eletronica.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDateTime;

@Entity
public class Voto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // O banco gera o ID (Auto Increment)
    private Long id;

    private Integer numeroCandidato; // Pode ser nulo (Branco) ou um número inválido (Nulo)

    private LocalDateTime dataHora = LocalDateTime.now(); // Pega a hora atual automaticamente

    public Voto() {}

    // Vamos criar um construtor facilitador
    public Voto(Integer numeroCandidato) {
        this.numeroCandidato = numeroCandidato;
    }

    public Long getId() { return id; }
    public Integer getNumeroCandidato() { return numeroCandidato; }
    public void setNumeroCandidato(Integer numeroCandidato) { this.numeroCandidato = numeroCandidato; }
}
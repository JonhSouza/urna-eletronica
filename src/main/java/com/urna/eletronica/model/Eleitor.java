package com.urna.eletronica.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.time.LocalDateTime;

@Entity
public class Eleitor {

    @Id
    private String matricula; // A matrícula identifica unicamente o aluno

    private LocalDateTime dataVoto;

    public Eleitor() {}

    public Eleitor(String matricula) {
        this.matricula = matricula;
        this.dataVoto = LocalDateTime.now();
    }

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }
}
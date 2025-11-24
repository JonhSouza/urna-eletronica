package com.urna.eletronica.repository;

import com.urna.eletronica.model.Candidato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CandidatoRepository extends JpaRepository<Candidato, Integer> {
    // O Spring cria automaticamente métodos como findAll(), findById(), save()
}
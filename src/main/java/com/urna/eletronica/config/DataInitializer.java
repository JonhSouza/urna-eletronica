package com.urna.eletronica.config;

import com.urna.eletronica.model.Candidato;
import com.urna.eletronica.repository.CandidatoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import java.util.Arrays;

@Configuration
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private CandidatoRepository candidatoRepository;

    @Override
    public void run(String... args) throws Exception {
        // Se não tiver candidatos, cria os padrões
        if (candidatoRepository.count() == 0) {

            Candidato c1 = new Candidato();
            c1.setNumero(10);
            c1.setNomeProfessor("CANDIDATO 01");
            c1.setNomeVice("VICE 01");
            c1.setFotoUrl("foto1.jpg");

            Candidato c2 = new Candidato();
            c2.setNumero(20);
            c2.setNomeProfessor("CANDIDATO 02");
            c2.setNomeVice("VICE 02");
            c2.setFotoUrl("foto2.jpg");

            candidatoRepository.saveAll(Arrays.asList(c1, c2));
            System.out.println("--- BANCO ATUALIZADO: CANDIDATOS SEM PARTIDO ---");
        }
    }
}
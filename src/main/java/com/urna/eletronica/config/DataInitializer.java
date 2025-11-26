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
            c1.setNomeProfessor("Camila Pires");
            c1.setNomeVice("Bruna Pires");
            c1.setFotoUrl("candidato-1.jpg");

            Candidato c2 = new Candidato();
            c2.setNumero(20);
            c2.setNomeProfessor("Patrícia Otavia");
            c2.setNomeVice("Roberto Sérgio");
            c2.setFotoUrl("candidato-2.jpg");

            candidatoRepository.saveAll(Arrays.asList(c1, c2));
            System.out.println("--- BANCO ATUALIZADO: CANDIDATOS SEM PARTIDO ---");
        }
    }
}
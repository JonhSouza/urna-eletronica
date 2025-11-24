package com.urna.eletronica.service;

import com.urna.eletronica.model.Eleitor;
import com.urna.eletronica.model.Voto;
import com.urna.eletronica.repository.EleitorRepository;
import com.urna.eletronica.repository.VotoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

@Service
public class VotacaoService {

    @Autowired
    private EleitorRepository eleitorRepository;

    @Autowired
    private VotoRepository votoRepository;

    @Transactional // Garante que, se der erro no meio, desfaz tudo (rollback)
    public void registrarVoto(String matricula, Integer numeroCandidato) {

        // 1. Verifica se o eleitor já votou (se a matrícula já está no banco)
        if (eleitorRepository.existsById(matricula)) {
            throw new RuntimeException("Eleitor com matrícula " + matricula + " já votou!");
        }

        // 2. Registra que este aluno votou AGORA
        Eleitor eleitor = new Eleitor(matricula);
        eleitorRepository.save(eleitor);

        // 3. Salva o voto na urna
        // Se numeroCandidato vier nulo, é voto em branco.
        Voto voto = new Voto(numeroCandidato);
        votoRepository.save(voto);

        System.out.println("Voto registrado para matrícula: " + matricula);
    }
}
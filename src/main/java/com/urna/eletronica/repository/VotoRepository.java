package com.urna.eletronica.repository;

import com.urna.eletronica.model.Voto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface VotoRepository extends JpaRepository<Voto, Long> {

    // Método personalizado para contar votos agrupados por candidato (para a apuração)
    // Isso cria um SQL do tipo: SELECT numero_candidato, COUNT(*) FROM votos GROUP BY numero_candidato
    @Query("SELECT v.numeroCandidato, COUNT(v) FROM Voto v GROUP BY v.numeroCandidato")
    List<Object[]> contagemTotalVotos();
}
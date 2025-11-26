package com.urna.eletronica.controller;

import com.urna.eletronica.model.Candidato;
import com.urna.eletronica.repository.CandidatoRepository;
import com.urna.eletronica.repository.VotoRepository;
import com.urna.eletronica.service.VotacaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UrnaController {

    @Autowired private CandidatoRepository candidatoRepository;
    @Autowired private VotacaoService votacaoService;
    @Autowired private VotoRepository votoRepository;
    @Autowired private com.urna.eletronica.repository.EleitorRepository eleitorRepository;

    // --- VARIÁVEIS PARA O DELAY PÚBLICO ---
    private Map<String, Object> cachePublico = new LinkedHashMap<>();
    private LocalDateTime ultimaAtualizacaoPublica = LocalDateTime.now().minusMinutes(10); // Começa "velho" para forçar update
    private final int MINUTOS_DELAY = 3; // DEFINA AQUI O TEMPO DO DELAY (ex: 1 ou 2 minutos)

    // --- ENDPOINTS EXISTENTES (Candidatos, Votar, Verificar) ---
    @GetMapping("/candidatos")
    public List<Candidato> listarCandidatos() { return candidatoRepository.findAll(); }

    @PostMapping("/votar")
    public ResponseEntity<String> votar(@RequestBody VotoDTO dados) {
        try {
            votacaoService.registrarVoto(dados.matricula(), dados.numero());
            return ResponseEntity.ok("Voto confirmado");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/verificar/{matricula}")
    public ResponseEntity<String> verificar(@PathVariable String matricula) {
        // 1. Validação de formato (Apenas números e mínimo 10 dígitos)
        // O regex "\\d+" significa "apenas dígitos"
        if (matricula == null || !matricula.matches("\\d+") || matricula.length() < 10) {
            return ResponseEntity.badRequest().body("Matrícula inválida! Digite no mínimo 10 números.");
        }

        // 2. Verifica se já votou
        if(eleitorRepository.existsById(matricula)) {
            return ResponseEntity.status(409).body("Este eleitor já votou!");
        }

        return ResponseEntity.ok("Liberado");
    }

    // --- APURAÇÃO REAL (ADMIN - PROTEGIDA) ---
    @GetMapping("/apuracao")
    public ResponseEntity<?> verApuracaoAdmin(@RequestParam String senha) {
        if (!"admin123".equals(senha)) return ResponseEntity.status(401).body("Senha incorreta");
        return ResponseEntity.ok(gerarRelatorioAtual()); // Sempre retorna o tempo real
    }

    // --- APURAÇÃO PÚBLICA (COM DELAY - SEM SENHA) ---
    @GetMapping("/publico")
    public ResponseEntity<?> verPlacarPublico() {
        // Verifica se já passou o tempo do delay (ex: 1 minuto) desde a última atualização
        if (LocalDateTime.now().isAfter(ultimaAtualizacaoPublica.plusMinutes(MINUTOS_DELAY))) {
            // Se passou, calcula tudo de novo e atualiza o cache
            cachePublico = generarRelatorioCompleto();
            ultimaAtualizacaoPublica = LocalDateTime.now();
            System.out.println("--- CACHE PÚBLICO ATUALIZADO ---");
        }
        // Se não passou, retorna o dado antigo (o cache)
        return ResponseEntity.ok(cachePublico);
    }

    // --- MÉTODOS AUXILIARES ---

    // Gera apenas o mapa simples (chave -> valor) para o Admin
    private Map<String, Long> gerarRelatorioAtual() {
        List<Object[]> votosBrutos = votoRepository.contagemTotalVotos();
        Map<String, Long> relatorio = new LinkedHashMap<>();
        long totalBrancos = 0;
        long totalNulos = 0;

        for (Object[] linha : votosBrutos) {
            Integer num = (Integer) linha[0];
            Long qtd = (Long) linha[1];
            if (num == null) {
                totalBrancos += qtd;
            } else {
                Candidato cand = candidatoRepository.findById(num).orElse(null);
                if (cand != null) {
                    relatorio.put(cand.getNumero() + " - " + cand.getNomeProfessor(), qtd);
                } else {
                    totalNulos += qtd;
                }
            }
        }
        relatorio.put("BRANCOS", totalBrancos);
        relatorio.put("NULOS", totalNulos);
        return relatorio;
    }

    // Gera um relatório mais rico para o Dashboard (inclui hora da atualização)
    private Map<String, Object> generarRelatorioCompleto() {
        Map<String, Long> dadosVotos = gerarRelatorioAtual();
        Map<String, Object> respostaCompleta = new LinkedHashMap<>();

        // Calcula total geral para fazer porcentagem
        long totalGeral = dadosVotos.values().stream().mapToLong(Long::longValue).sum();

        respostaCompleta.put("votos", dadosVotos);
        respostaCompleta.put("totalGeral", totalGeral);
        respostaCompleta.put("ultimaAtualizacao", LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));

        return respostaCompleta;
    }
}

record VotoDTO(String matricula, Integer numero) {}
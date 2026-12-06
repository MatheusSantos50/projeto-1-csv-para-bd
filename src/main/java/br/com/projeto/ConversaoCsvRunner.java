package br.com.projeto;

import br.com.projeto.repository.AtaqueCiberneticoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
public class ConversaoCsvRunner implements ApplicationRunner {
    private static final Logger LOGGER = LoggerFactory.getLogger(ConversaoCsvRunner.class);

    private final LeitorCsvService leitorCsv;
    private final AtaqueCiberneticoRepository repositorio;
    private final RelatorioErrosCsvService relatorioErros;
    private final FingerprintAtaqueService fingerprints;

    public ConversaoCsvRunner(
            LeitorCsvService leitorCsv,
            AtaqueCiberneticoRepository repositorio,
            RelatorioErrosCsvService relatorioErros,
            FingerprintAtaqueService fingerprints
    ) {
        this.leitorCsv = leitorCsv;
        this.repositorio = repositorio;
        this.relatorioErros = relatorioErros;
        this.fingerprints = fingerprints;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        String caminho = args.containsOption("csv")
                ? args.getOptionValues("csv").getFirst()
                : "data/cybersecurity_attacks.csv";

        try {
            ResultadoLeituraCsv resultado = leitorCsv.lerAtaques(Path.of(caminho));
            System.out.printf("Objetos AtaqueCibernetico válidos: %d%n", resultado.ataques().size());

            if (!resultado.erros().isEmpty()) {
                Path destinoRelatorio = args.containsOption("relatorio-erros")
                        ? Path.of(args.getOptionValues("relatorio-erros").getFirst())
                        : relatorioErros.caminhoPadrao();
                Path relatorioGerado = relatorioErros.gerar(resultado.erros(), destinoRelatorio);
                LOGGER.warn(
                        "Importação parcial de '{}': {} válido(s), {} rejeitado(s). Relatório: {}",
                        caminho,
                        resultado.ataques().size(),
                        resultado.erros().size(),
                        relatorioGerado
                );
            } else {
                LOGGER.info("Nenhum registro inválido encontrado no CSV '{}'.", caminho);
            }

            Set<String> fingerprintsExistentes = new HashSet<>();
            for (AtaqueCibernetico existente : repositorio.findAll()) {
                String fingerprint = existente.getCsvFingerprint();
                if (fingerprint == null) {
                    fingerprint = fingerprints.gerar(existente);
                }
                fingerprintsExistentes.add(fingerprint);
            }

            List<AtaqueCibernetico> novos = new ArrayList<>();
            int duplicados = 0;
            for (AtaqueCibernetico ataque : resultado.ataques()) {
                String fingerprint = fingerprints.gerar(ataque);
                if (fingerprintsExistentes.add(fingerprint)) {
                    ataque.setCsvFingerprint(fingerprint);
                    novos.add(ataque);
                } else {
                    duplicados++;
                }
            }

            List<AtaqueCibernetico> persistidos = repositorio.saveAll(novos);
            System.out.printf("Registros persistidos no PostgreSQL: %d%n", persistidos.size());
            System.out.printf("Registros duplicados ignorados: %d%n", duplicados);
            LOGGER.info("Importação concluída: {} inserido(s), {} duplicado(s) ignorado(s).",
                    persistidos.size(), duplicados);
        } catch (IOException erro) {
            LOGGER.error(
                    "Falha de arquivo ou de relatório durante a importação de '{}': {}",
                    caminho,
                    erro.getMessage(),
                    erro
            );
            throw erro;
        } catch (RuntimeException erro) {
            LOGGER.error("Falha inesperada durante a importação de '{}': {}", caminho, erro.getMessage(), erro);
            throw erro;
        }
    }
}

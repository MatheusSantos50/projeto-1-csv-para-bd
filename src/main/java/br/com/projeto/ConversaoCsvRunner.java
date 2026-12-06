package br.com.projeto;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

@Component
public class ConversaoCsvRunner implements ApplicationRunner {
    private static final Logger LOGGER = LoggerFactory.getLogger(ConversaoCsvRunner.class);

    private final LeitorCsvService leitorCsv;

    public ConversaoCsvRunner(LeitorCsvService leitorCsv) {
        this.leitorCsv = leitorCsv;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        String caminho = args.containsOption("csv")
                ? args.getOptionValues("csv").getFirst()
                : "data/cybersecurity_attacks.csv";

        try {
            List<AtaqueCibernetico> ataques = leitorCsv.lerAtaques(Path.of(caminho));
            System.out.printf("Objetos AtaqueCibernetico criados: %d%n", ataques.size());
        } catch (IOException | DadosInvalidosException erro) {
            LOGGER.error("Importação do CSV '{}' cancelada: {}", caminho, erro.getMessage());
            throw erro;
        }
    }
}

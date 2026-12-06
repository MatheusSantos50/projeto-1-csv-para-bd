package br.com.projeto;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.nio.file.Path;
import java.util.List;

@Component
public class ConversaoCsvRunner implements ApplicationRunner {
    private final LeitorCsvService leitorCsv;

    public ConversaoCsvRunner(LeitorCsvService leitorCsv) {
        this.leitorCsv = leitorCsv;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        String caminho = args.containsOption("csv")
                ? args.getOptionValues("csv").getFirst()
                : "data/cybersecurity_attacks.csv";

        List<AtaqueCibernetico> ataques = leitorCsv.lerAtaques(Path.of(caminho));
        System.out.printf("Objetos AtaqueCibernetico criados: %d%n", ataques.size());
    }
}

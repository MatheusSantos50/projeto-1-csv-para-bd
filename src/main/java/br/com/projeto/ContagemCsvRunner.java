package br.com.projeto;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.nio.file.Path;

@Component
public class ContagemCsvRunner implements ApplicationRunner {
    private final LeitorCsvService leitorCsv;

    public ContagemCsvRunner(LeitorCsvService leitorCsv) {
        this.leitorCsv = leitorCsv;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        String caminho = args.containsOption("csv")
                ? args.getOptionValues("csv").getFirst()
                : "data/cybersecurity_attacks.csv";

        long quantidade = leitorCsv.contarRegistros(Path.of(caminho));
        System.out.printf("Registros CSV lidos: %d%n", quantidade);
    }
}

package br.com.projeto;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.springframework.stereotype.Service;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

@Service
public class RelatorioErrosCsvService {
    private static final DateTimeFormatter FORMATO_NOME_ARQUIVO =
            DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss-SSS");

    public Path caminhoPadrao() {
        String instante = LocalDateTime.now().format(FORMATO_NOME_ARQUIVO);
        String identificador = UUID.randomUUID().toString().substring(0, 8);
        return Path.of("relatorios", "erros-importacao-" + instante + "-" + identificador + ".csv");
    }

    public Path gerar(List<ErroImportacaoCsv> erros, Path caminho) throws IOException {
        if (erros.isEmpty()) {
            throw new IllegalArgumentException("Não há erros para incluir no relatório.");
        }

        Path destino = caminho.toAbsolutePath().normalize();
        Files.createDirectories(destino.getParent());

        CSVFormat formato = CSVFormat.DEFAULT.builder()
                .setHeader("numero_registro", "erro")
                .get();

        try (BufferedWriter writer = Files.newBufferedWriter(
                destino,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.WRITE
        ); CSVPrinter printer = new CSVPrinter(writer, formato)) {
            for (ErroImportacaoCsv erro : erros) {
                printer.printRecord(erro.numeroRegistro(), erro.mensagem());
            }
        }

        return destino;
    }
}

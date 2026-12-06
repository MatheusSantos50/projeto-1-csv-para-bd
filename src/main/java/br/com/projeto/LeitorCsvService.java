package br.com.projeto;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

@Service
public class LeitorCsvService {
    private static final List<String> CABECALHOS = List.of(
            "Timestamp", "Source IP Address", "Destination IP Address", "Source Port",
            "Destination Port", "Protocol", "Packet Length", "Packet Type", "Traffic Type",
            "Payload Data", "Malware Indicators", "Anomaly Scores", "Alerts/Warnings",
            "Attack Type", "Attack Signature", "Action Taken", "Severity Level",
            "User Information", "Device Information", "Network Segment", "Geo-location Data",
            "Proxy Information", "Firewall Logs", "IDS/IPS Alerts", "Log Source"
    );

    public long contarRegistros(Path caminho) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(caminho, StandardCharsets.UTF_8)) {
            reader.mark(1);
            if (reader.read() != '\uFEFF') {
                reader.reset();
            }

            CSVFormat formato = CSVFormat.DEFAULT.builder()
                    .setHeader()
                    .setSkipHeaderRecord(true)
                    .setIgnoreEmptyLines(true)
                    .setTrim(true)
                    .build();

            try (CSVParser parser = formato.parse(reader)) {
                if (!parser.getHeaderNames().equals(CABECALHOS)) {
                    throw new IOException("Cabeçalho CSV incompatível: são esperadas as 25 colunas oficiais do dataset.");
                }
                long quantidade = 0;
                for (CSVRecord registro : parser) {
                    if (registro.size() != CABECALHOS.size()) {
                        throw new IOException("Registro CSV " + registro.getRecordNumber()
                                + " contém " + registro.size() + " campos; esperados 25.");
                    }
                    quantidade++;
                }
                return quantidade;
            }
        }
    }
}

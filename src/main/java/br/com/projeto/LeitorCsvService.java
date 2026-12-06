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
import java.util.ArrayList;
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

    private static final CSVFormat FORMATO_CSV = CSVFormat.DEFAULT.builder()
            .setHeader()
            .setSkipHeaderRecord(true)
            .setIgnoreEmptyLines(true)
            .setTrim(true)
            .get();

    private final AtaqueCiberneticoMapper mapper = new AtaqueCiberneticoMapper();
    private final Validador<AtaqueCibernetico> validador =
            new ValidadorAtaqueCiberneticoPadrao();

    public long contarRegistros(Path caminho) throws IOException {
        try (CSVParser parser = abrirParser(caminho)) {
            validarCabecalho(parser);
            long quantidade = 0;
            for (CSVRecord registro : parser) {
                validarQuantidadeCampos(registro);
                quantidade++;
            }
            return quantidade;
        }
    }

    public ResultadoLeituraCsv lerAtaques(Path caminho) throws IOException {
        try (CSVParser parser = abrirParser(caminho)) {
            validarCabecalho(parser);
            List<AtaqueCibernetico> ataques = new ArrayList<>();
            List<ErroImportacaoCsv> erros = new ArrayList<>();
            for (CSVRecord registro : parser) {
                if (registro.size() != CABECALHOS.size()) {
                    erros.add(new ErroImportacaoCsv(
                            registro.getRecordNumber(),
                            "Contém " + registro.size() + " campos; esperados " + CABECALHOS.size() + "."
                    ));
                    continue;
                }
                try {
                    AtaqueCibernetico ataque = mapper.mapear(registro);
                    validador.validar(ataque);
                    ataques.add(ataque);
                } catch (DadosInvalidosException erro) {
                    DadosInvalidosException erroComRegistro = erro.noRegistro(registro.getRecordNumber());
                    erros.add(new ErroImportacaoCsv(
                            erroComRegistro.getNumeroRegistro(),
                            erroComRegistro.getMessage()
                    ));
                }
            }
            return new ResultadoLeituraCsv(ataques, erros);
        }
    }

    private CSVParser abrirParser(Path caminho) throws IOException {
        BufferedReader reader = Files.newBufferedReader(caminho, StandardCharsets.UTF_8);
        try {
            reader.mark(1);
            if (reader.read() != '\uFEFF') {
                reader.reset();
            }
            return FORMATO_CSV.parse(reader);
        } catch (IOException | RuntimeException erro) {
            try {
                reader.close();
            } catch (IOException erroFechamento) {
                erro.addSuppressed(erroFechamento);
            }
            throw erro;
        }
    }

    private void validarCabecalho(CSVParser parser) throws IOException {
        if (!parser.getHeaderNames().equals(CABECALHOS)) {
            throw new IOException("Cabeçalho CSV incompatível: são esperadas as 25 colunas oficiais do dataset.");
        }
    }

    private void validarQuantidadeCampos(CSVRecord registro) throws IOException {
        if (registro.size() != CABECALHOS.size()) {
            throw new IOException("Registro CSV " + registro.getRecordNumber()
                    + " contém " + registro.size() + " campos; esperados 25.");
        }
    }
}

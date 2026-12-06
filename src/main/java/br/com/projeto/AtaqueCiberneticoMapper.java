package br.com.projeto;

import org.apache.commons.csv.CSVRecord;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/** Converte uma linha do CSV em um objeto de domínio. */
public class AtaqueCiberneticoMapper {
    private static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss");

    public AtaqueCibernetico mapear(CSVRecord registro) throws DadosInvalidosException {
        return new AtaqueCibernetico(
                dataHora(registro, 0, "Timestamp"),
                texto(registro, 1),
                texto(registro, 2),
                inteiro(registro, 3, "Source Port"),
                inteiro(registro, 4, "Destination Port"),
                texto(registro, 5),
                inteiro(registro, 6, "Packet Length"),
                texto(registro, 7),
                texto(registro, 8),
                texto(registro, 9),
                texto(registro, 10),
                decimal(registro, 11, "Anomaly Scores"),
                texto(registro, 12),
                texto(registro, 13),
                texto(registro, 14),
                texto(registro, 15),
                texto(registro, 16),
                texto(registro, 17),
                texto(registro, 18),
                texto(registro, 19),
                texto(registro, 20),
                texto(registro, 21),
                texto(registro, 22),
                texto(registro, 23),
                texto(registro, 24)
        );
    }

    private String texto(CSVRecord registro, int coluna) {
        String valor = registro.get(coluna);
        return valor.isBlank() ? null : valor;
    }

    private LocalDateTime dataHora(CSVRecord registro, int coluna, String nomeCampo)
            throws DadosInvalidosException {
        String valor = texto(registro, coluna);
        if (valor == null) {
            return null;
        }
        try {
            return LocalDateTime.parse(valor, FORMATO_DATA);
        } catch (DateTimeParseException erro) {
            throw erroCampo(nomeCampo, valor, "yyyy-MM-dd HH:mm:ss");
        }
    }

    private Integer inteiro(CSVRecord registro, int coluna, String nomeCampo)
            throws DadosInvalidosException {
        String valor = texto(registro, coluna);
        if (valor == null) {
            return null;
        }
        try {
            return Integer.valueOf(valor);
        } catch (NumberFormatException erro) {
            throw erroCampo(nomeCampo, valor, "um número inteiro");
        }
    }

    private BigDecimal decimal(CSVRecord registro, int coluna, String nomeCampo)
            throws DadosInvalidosException {
        String valor = texto(registro, coluna);
        if (valor == null) {
            return null;
        }
        try {
            return new BigDecimal(valor);
        } catch (NumberFormatException erro) {
            throw erroCampo(nomeCampo, valor, "um número decimal");
        }
    }

    private DadosInvalidosException erroCampo(String campo, String valor, String esperado) {
        return new DadosInvalidosException(
                campo + " contém '" + valor + "'; esperado " + esperado + "."
        );
    }
}

package br.com.projeto;

import org.apache.commons.csv.CSVRecord;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** Converte uma linha do CSV em um objeto de domínio. */
public class AtaqueCiberneticoMapper {
    private static final DateTimeFormatter FORMATO_DATA =
            DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss");

    public AtaqueCibernetico mapear(CSVRecord registro) {
        return new AtaqueCibernetico(
                dataHora(registro, 0),
                texto(registro, 1),
                texto(registro, 2),
                inteiro(registro, 3),
                inteiro(registro, 4),
                texto(registro, 5),
                inteiro(registro, 6),
                texto(registro, 7),
                texto(registro, 8),
                texto(registro, 9),
                texto(registro, 10),
                decimal(registro, 11),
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

    private LocalDateTime dataHora(CSVRecord registro, int coluna) {
        String valor = texto(registro, coluna);
        return valor == null ? null : LocalDateTime.parse(valor, FORMATO_DATA);
    }

    private Integer inteiro(CSVRecord registro, int coluna) {
        String valor = texto(registro, coluna);
        return valor == null ? null : Integer.valueOf(valor);
    }

    private BigDecimal decimal(CSVRecord registro, int coluna) {
        String valor = texto(registro, coluna);
        return valor == null ? null : new BigDecimal(valor);
    }
}

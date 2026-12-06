package br.com.projeto;

import java.util.List;

/** Registros válidos e falhas recuperáveis encontrados durante a leitura do CSV. */
public record ResultadoLeituraCsv(
        List<AtaqueCibernetico> ataques,
        List<ErroImportacaoCsv> erros
) {
    public ResultadoLeituraCsv {
        ataques = List.copyOf(ataques);
        erros = List.copyOf(erros);
    }
}

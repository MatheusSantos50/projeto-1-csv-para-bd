package br.com.projeto;

/** Falha recuperável associada a um registro de dados do CSV. */
public record ErroImportacaoCsv(long numeroRegistro, String mensagem) {
}

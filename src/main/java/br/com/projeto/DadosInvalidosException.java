package br.com.projeto;

import java.util.List;

/** Exceção com os problemas encontrados em um registro do CSV. */
public class DadosInvalidosException extends Exception {
    private final List<String> problemas;
    private final Long numeroRegistro;

    public DadosInvalidosException(String problema) {
        this(List.of(problema), null);
    }

    public DadosInvalidosException(List<String> problemas) {
        this(problemas, null);
    }

    private DadosInvalidosException(List<String> problemas, Long numeroRegistro) {
        super(mensagem(problemas, numeroRegistro));
        if (problemas == null || problemas.isEmpty()) {
            throw new IllegalArgumentException("A exceção precisa informar ao menos um problema.");
        }
        this.problemas = List.copyOf(problemas);
        this.numeroRegistro = numeroRegistro;
    }

    public List<String> getProblemas() {
        return problemas;
    }

    public Long getNumeroRegistro() {
        return numeroRegistro;
    }

    public DadosInvalidosException noRegistro(long numeroRegistro) {
        return new DadosInvalidosException(problemas, numeroRegistro);
    }

    private static String mensagem(List<String> problemas, Long numeroRegistro) {
        String detalhe = String.join("; ", problemas);
        return numeroRegistro == null
                ? "Dados inválidos: " + detalhe
                : "Registro CSV " + numeroRegistro + " inválido: " + detalhe;
    }
}

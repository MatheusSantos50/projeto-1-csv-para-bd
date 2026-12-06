package br.com.projeto;

/** Contrato para validar um objeto do domínio. */
public interface Validador<T> {
    void validar(T objeto) throws DadosInvalidosException;
}

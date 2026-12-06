package br.com.projeto;

import java.util.ArrayList;
import java.util.List;

/** Reúne as regras comuns de validação de um ataque cibernético. */
public abstract class ValidadorAtaqueCiberneticoBase implements Validador<AtaqueCibernetico> {
    @Override
    public final void validar(AtaqueCibernetico ataque) throws DadosInvalidosException {
        if (ataque == null) {
            throw new DadosInvalidosException("O objeto AtaqueCibernetico não pode ser nulo.");
        }

        List<String> problemas = new ArrayList<>();
        exigirPresente(ataque.getTimestamp(), "Timestamp", problemas);
        exigirTexto(ataque.getSourceIpAddress(), "Source IP Address", problemas);
        exigirTexto(ataque.getDestinationIpAddress(), "Destination IP Address", problemas);
        exigirPresente(ataque.getSourcePort(), "Source Port", problemas);
        exigirPresente(ataque.getDestinationPort(), "Destination Port", problemas);
        exigirTexto(ataque.getProtocol(), "Protocol", problemas);
        exigirPresente(ataque.getPacketLength(), "Packet Length", problemas);

        validarRegrasEspecificas(ataque, problemas);

        if (!problemas.isEmpty()) {
            throw new DadosInvalidosException(problemas);
        }
    }

    protected abstract void validarRegrasEspecificas(
            AtaqueCibernetico ataque,
            List<String> problemas
    );

    protected void exigirPresente(Object valor, String campo, List<String> problemas) {
        if (valor == null) {
            problemas.add(campo + " é obrigatório.");
        }
    }

    protected void exigirTexto(String valor, String campo, List<String> problemas) {
        if (valor == null || valor.isBlank()) {
            problemas.add(campo + " é obrigatório.");
        }
    }
}

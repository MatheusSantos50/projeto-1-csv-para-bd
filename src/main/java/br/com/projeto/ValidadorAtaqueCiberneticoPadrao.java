package br.com.projeto;

import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

/** Validação padrão para os campos tipados do dataset. */
public class ValidadorAtaqueCiberneticoPadrao extends ValidadorAtaqueCiberneticoBase {
    @Override
    protected void validarRegrasEspecificas(
            AtaqueCibernetico ataque,
            List<String> problemas
    ) {
        validarEnderecoIp(ataque.getSourceIpAddress(), "Source IP Address", problemas);
        validarEnderecoIp(ataque.getDestinationIpAddress(), "Destination IP Address", problemas);
        validarPorta(ataque.getSourcePort(), "Source Port", problemas);
        validarPorta(ataque.getDestinationPort(), "Destination Port", problemas);

        if (ataque.getPacketLength() != null && ataque.getPacketLength() < 0) {
            problemas.add("Packet Length não pode ser negativo.");
        }
        if (ataque.getAnomalyScores() != null && ataque.getAnomalyScores().signum() < 0) {
            problemas.add("Anomaly Scores não pode ser negativo.");
        }
    }

    private void validarPorta(Integer porta, String campo, List<String> problemas) {
        if (porta != null && (porta < 0 || porta > 65535)) {
            problemas.add(campo + " deve estar entre 0 e 65535.");
        }
    }

    private void validarEnderecoIp(String endereco, String campo, List<String> problemas) {
        if (endereco == null || endereco.isBlank()) {
            return;
        }
        if (!ipValido(endereco)) {
            problemas.add(campo + " não contém um endereço IPv4 ou IPv6 válido.");
        }
    }

    private boolean ipValido(String endereco) {
        if (endereco.contains(":")) {
            if (!endereco.matches("[0-9a-fA-F:.]+")) {
                return false;
            }
            try {
                InetAddress ip = InetAddress.getByName(endereco);
                return ip instanceof Inet6Address || endereco.startsWith("::ffff:");
            } catch (UnknownHostException erro) {
                return false;
            }
        }

        String[] octetos = endereco.split("\\.", -1);
        if (octetos.length != 4) {
            return false;
        }
        for (String octeto : octetos) {
            if (!octeto.matches("\\d{1,3}") || Integer.parseInt(octeto) > 255) {
                return false;
            }
        }
        return true;
    }
}

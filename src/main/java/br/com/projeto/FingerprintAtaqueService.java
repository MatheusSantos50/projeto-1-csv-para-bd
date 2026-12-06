package br.com.projeto;

import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.List;

/** Gera uma chave estável a partir dos 25 campos do registro importado. */
@Service
public class FingerprintAtaqueService {
    public String gerar(AtaqueCibernetico ataque) {
        List<String> campos = java.util.Arrays.asList(
                normalizar(ataque.getTimestamp() == null ? null : ataque.getTimestamp().toString()),
                normalizar(ataque.getSourceIpAddress()),
                normalizar(ataque.getDestinationIpAddress()),
                normalizar(ataque.getSourcePort()),
                normalizar(ataque.getDestinationPort()),
                normalizar(ataque.getProtocol()),
                normalizar(ataque.getPacketLength()),
                normalizar(ataque.getPacketType()),
                normalizar(ataque.getTrafficType()),
                normalizar(ataque.getPayloadData()),
                normalizar(ataque.getMalwareIndicators()),
                normalizar(ataque.getAnomalyScores()),
                normalizar(ataque.getAlertsWarnings()),
                normalizar(ataque.getAttackType()),
                normalizar(ataque.getAttackSignature()),
                normalizar(ataque.getActionTaken()),
                normalizar(ataque.getSeverityLevel()),
                normalizar(ataque.getUserInformation()),
                normalizar(ataque.getDeviceInformation()),
                normalizar(ataque.getNetworkSegment()),
                normalizar(ataque.getGeoLocationData()),
                normalizar(ataque.getProxyInformation()),
                normalizar(ataque.getFirewallLogs()),
                normalizar(ataque.getIdsIpsAlerts()),
                normalizar(ataque.getLogSource())
        );

        try {
            ByteArrayOutputStream bytes = new ByteArrayOutputStream();
            try (DataOutputStream data = new DataOutputStream(bytes)) {
                for (String campo : campos) {
                    if (campo == null) {
                        data.writeInt(-1);
                    } else {
                        byte[] valor = campo.getBytes(StandardCharsets.UTF_8);
                        data.writeInt(valor.length);
                        data.write(valor);
                    }
                }
            }
            return HexFormat.of().formatHex(
                    MessageDigest.getInstance("SHA-256").digest(bytes.toByteArray())
            );
        } catch (IOException | NoSuchAlgorithmException erro) {
            throw new IllegalStateException("Não foi possível calcular a impressão digital do registro.", erro);
        }
    }

    private String normalizar(Object valor) {
        if (valor == null) {
            return null;
        }
        if (valor instanceof java.math.BigDecimal decimal) {
            return decimal.setScale(4, RoundingMode.HALF_UP).toPlainString();
        }
        return valor.toString();
    }
}

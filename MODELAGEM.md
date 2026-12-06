# Etapa 02 — Análise das colunas e modelagem

O arquivo de origem possui 25 colunas. Os cabeçalhos abaixo são preservados exatamente como publicados; as propriedades seguem convenções Java.

| Cabeçalho CSV | Propriedade | Tipo Java |
|---|---|---|
| Timestamp | timestamp | LocalDateTime |
| Source IP Address | sourceIpAddress | String |
| Destination IP Address | destinationIpAddress | String |
| Source Port | sourcePort | Integer |
| Destination Port | destinationPort | Integer |
| Protocol | protocol | String |
| Packet Length | packetLength | Integer |
| Packet Type | packetType | String |
| Traffic Type | trafficType | String |
| Payload Data | payloadData | String |
| Malware Indicators | malwareIndicators | String |
| Anomaly Scores | anomalyScores | BigDecimal |
| Alerts/Warnings | alertsWarnings | String |
| Attack Type | attackType | String |
| Attack Signature | attackSignature | String |
| Action Taken | actionTaken | String |
| Severity Level | severityLevel | String |
| User Information | userInformation | String |
| Device Information | deviceInformation | String |
| Network Segment | networkSegment | String |
| Geo-location Data | geoLocationData | String |
| Proxy Information | proxyInformation | String |
| Firewall Logs | firewallLogs | String |
| IDS/IPS Alerts | idsIpsAlerts | String |
| Log Source | logSource | String |

## Escolha dos tipos

- Timestamp usa LocalDateTime; o dataset registra data e hora sem deslocamento/fuso horário.
- Endereços IP e campos descritivos, indicadores e logs usam String, preservando os valores originais.
- Source Port, Destination Port e Packet Length usam Integer, pois são números inteiros e podem estar ausentes até a validação.
- Anomaly Scores usa BigDecimal para preservar precisão decimal.
- A classe é um POJO: atributos privados, construtor vazio, construtor completo e getters/setters. O mapeamento JPA fica para a etapa correspondente.

Dataset: [Cyber Security Attacks — Kaggle](https://www.kaggle.com/datasets/teamincribo/cyber-security-attacks?select=cybersecurity_attacks.csv).

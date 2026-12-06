package br.com.projeto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/** Registro do dataset Cyber Security Attacks, composto por 25 colunas do CSV. */
public class AtaqueCibernetico {
    private LocalDateTime timestamp;
    private String sourceIpAddress;
    private String destinationIpAddress;
    private Integer sourcePort;
    private Integer destinationPort;
    private String protocol;
    private Integer packetLength;
    private String packetType;
    private String trafficType;
    private String payloadData;
    private String malwareIndicators;
    private BigDecimal anomalyScores;
    private String alertsWarnings;
    private String attackType;
    private String attackSignature;
    private String actionTaken;
    private String severityLevel;
    private String userInformation;
    private String deviceInformation;
    private String networkSegment;
    private String geoLocationData;
    private String proxyInformation;
    private String firewallLogs;
    private String idsIpsAlerts;
    private String logSource;

    public AtaqueCibernetico() { }

    public AtaqueCibernetico(
            LocalDateTime timestamp,
            String sourceIpAddress,
            String destinationIpAddress,
            Integer sourcePort,
            Integer destinationPort,
            String protocol,
            Integer packetLength,
            String packetType,
            String trafficType,
            String payloadData,
            String malwareIndicators,
            BigDecimal anomalyScores,
            String alertsWarnings,
            String attackType,
            String attackSignature,
            String actionTaken,
            String severityLevel,
            String userInformation,
            String deviceInformation,
            String networkSegment,
            String geoLocationData,
            String proxyInformation,
            String firewallLogs,
            String idsIpsAlerts,
            String logSource) {
        this.timestamp = timestamp;
        this.sourceIpAddress = sourceIpAddress;
        this.destinationIpAddress = destinationIpAddress;
        this.sourcePort = sourcePort;
        this.destinationPort = destinationPort;
        this.protocol = protocol;
        this.packetLength = packetLength;
        this.packetType = packetType;
        this.trafficType = trafficType;
        this.payloadData = payloadData;
        this.malwareIndicators = malwareIndicators;
        this.anomalyScores = anomalyScores;
        this.alertsWarnings = alertsWarnings;
        this.attackType = attackType;
        this.attackSignature = attackSignature;
        this.actionTaken = actionTaken;
        this.severityLevel = severityLevel;
        this.userInformation = userInformation;
        this.deviceInformation = deviceInformation;
        this.networkSegment = networkSegment;
        this.geoLocationData = geoLocationData;
        this.proxyInformation = proxyInformation;
        this.firewallLogs = firewallLogs;
        this.idsIpsAlerts = idsIpsAlerts;
        this.logSource = logSource;
    }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public String getSourceIpAddress() { return sourceIpAddress; }
    public void setSourceIpAddress(String sourceIpAddress) { this.sourceIpAddress = sourceIpAddress; }

    public String getDestinationIpAddress() { return destinationIpAddress; }
    public void setDestinationIpAddress(String destinationIpAddress) { this.destinationIpAddress = destinationIpAddress; }

    public Integer getSourcePort() { return sourcePort; }
    public void setSourcePort(Integer sourcePort) { this.sourcePort = sourcePort; }

    public Integer getDestinationPort() { return destinationPort; }
    public void setDestinationPort(Integer destinationPort) { this.destinationPort = destinationPort; }

    public String getProtocol() { return protocol; }
    public void setProtocol(String protocol) { this.protocol = protocol; }

    public Integer getPacketLength() { return packetLength; }
    public void setPacketLength(Integer packetLength) { this.packetLength = packetLength; }

    public String getPacketType() { return packetType; }
    public void setPacketType(String packetType) { this.packetType = packetType; }

    public String getTrafficType() { return trafficType; }
    public void setTrafficType(String trafficType) { this.trafficType = trafficType; }

    public String getPayloadData() { return payloadData; }
    public void setPayloadData(String payloadData) { this.payloadData = payloadData; }

    public String getMalwareIndicators() { return malwareIndicators; }
    public void setMalwareIndicators(String malwareIndicators) { this.malwareIndicators = malwareIndicators; }

    public BigDecimal getAnomalyScores() { return anomalyScores; }
    public void setAnomalyScores(BigDecimal anomalyScores) { this.anomalyScores = anomalyScores; }

    public String getAlertsWarnings() { return alertsWarnings; }
    public void setAlertsWarnings(String alertsWarnings) { this.alertsWarnings = alertsWarnings; }

    public String getAttackType() { return attackType; }
    public void setAttackType(String attackType) { this.attackType = attackType; }

    public String getAttackSignature() { return attackSignature; }
    public void setAttackSignature(String attackSignature) { this.attackSignature = attackSignature; }

    public String getActionTaken() { return actionTaken; }
    public void setActionTaken(String actionTaken) { this.actionTaken = actionTaken; }

    public String getSeverityLevel() { return severityLevel; }
    public void setSeverityLevel(String severityLevel) { this.severityLevel = severityLevel; }

    public String getUserInformation() { return userInformation; }
    public void setUserInformation(String userInformation) { this.userInformation = userInformation; }

    public String getDeviceInformation() { return deviceInformation; }
    public void setDeviceInformation(String deviceInformation) { this.deviceInformation = deviceInformation; }

    public String getNetworkSegment() { return networkSegment; }
    public void setNetworkSegment(String networkSegment) { this.networkSegment = networkSegment; }

    public String getGeoLocationData() { return geoLocationData; }
    public void setGeoLocationData(String geoLocationData) { this.geoLocationData = geoLocationData; }

    public String getProxyInformation() { return proxyInformation; }
    public void setProxyInformation(String proxyInformation) { this.proxyInformation = proxyInformation; }

    public String getFirewallLogs() { return firewallLogs; }
    public void setFirewallLogs(String firewallLogs) { this.firewallLogs = firewallLogs; }

    public String getIdsIpsAlerts() { return idsIpsAlerts; }
    public void setIdsIpsAlerts(String idsIpsAlerts) { this.idsIpsAlerts = idsIpsAlerts; }

    public String getLogSource() { return logSource; }
    public void setLogSource(String logSource) { this.logSource = logSource; }
}

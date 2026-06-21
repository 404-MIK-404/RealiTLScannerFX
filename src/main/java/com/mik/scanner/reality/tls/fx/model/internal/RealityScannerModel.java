package com.mik.scanner.reality.tls.fx.model.internal;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = {
        "ip",
        "origin",
        "certDomain",
        "certIssuer",
        "geoCode"
})
@JsonPropertyOrder({
        "IP",
        "ORIGIN",
        "CERT_DOMAIN",
        "CERT_ISSUER",
        "GEO_CODE"
})
public class RealityScannerModel {

    @JsonProperty("IP")
    private String ip;

    @JsonProperty("ORIGIN")
    private String origin;

    @JsonProperty("CERT_DOMAIN")
    private String certDomain;

    @JsonProperty("CERT_ISSUER")
    private String certIssuer;

    @JsonProperty("GEO_CODE")
    private String geoCode;
}

package com.mik.scanner.reality.tls.fx.model.internal;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = {"IP","ORIGIN","CERT_DOMAIN","CERT_ISSUER","GEO_CODE"})
public class RealityScannerModel {

    @JsonProperty("IP")
    private String IP;

    @JsonProperty("ORIGIN")
    private String ORIGIN;

    @JsonProperty("CERT_DOMAIN")
    private String CERT_DOMAIN;

    @JsonProperty("CERT_ISSUER")
    private String CERT_ISSUER;

    @JsonProperty("GEO_CODE")
    private String GEO_CODE;

}

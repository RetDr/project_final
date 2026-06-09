package com.uptc.parking.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.Base64Utils;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class SmsService {

    private static final Logger log = LoggerFactory.getLogger(SmsService.class);

    private final String gatewayUrl;
    private final String username;
    private final String password;
    private final RestTemplate restTemplate;

    public SmsService(
            @Value("${sms.gateway.url}") String gatewayUrl,
            @Value("${sms.gateway.username}") String username,
            @Value("${sms.gateway.password}") String password) {
        this.gatewayUrl = gatewayUrl;
        this.username = username;
        this.password = password;
        this.restTemplate = new RestTemplate();
    }

    public void enviarSms(String numero, String mensaje) {
        if (gatewayUrl.isBlank() || username.isBlank()) return;

        try {
            String auth = Base64Utils.encodeToString((username + ":" + password).getBytes());

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("Authorization", "Basic " + auth);

            String prefixedNumero = numero.startsWith("+") ? numero : "+57" + numero;
            Map<String, Object> body = Map.of(
                    "phoneNumbers", java.util.List.of(prefixedNumero),
                    "textMessage", Map.of("text", mensaje)
            );

            restTemplate.postForEntity(gatewayUrl, new HttpEntity<>(body, headers), String.class);
            log.info("SMS enviado exitosamente a {}", prefixedNumero);
        } catch (Exception e) {
            log.warn("Error al enviar SMS a {}: {}", numero, e.getMessage());
        }
    }
}

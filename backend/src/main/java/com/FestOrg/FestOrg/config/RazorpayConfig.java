package com.FestOrg.FestOrg.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import software.amazon.awssdk.services.secretsmanager.SecretsManagerClient;
import software.amazon.awssdk.services.secretsmanager.model.GetSecretValueRequest;
import software.amazon.awssdk.regions.Region;

import java.util.Map;

@Configuration
public class RazorpayConfig {

    @Bean
    public Map<String, String> razorpayCredentials() throws Exception {

        SecretsManagerClient client = SecretsManagerClient.builder()
                .region(Region.US_EAST_1)
                .build();

        GetSecretValueRequest request = GetSecretValueRequest.builder()
                .secretId("prod/festorg/razorpay")
                .build();

        String secret = client.getSecretValue(request).secretString();

        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(secret, Map.class);
    }
}

package com.FestOrg.FestOrg.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;
import com.zaxxer.hikari.HikariDataSource;

import software.amazon.awssdk.services.secretsmanager.SecretsManagerClient;
import software.amazon.awssdk.services.secretsmanager.model.GetSecretValueRequest;
import software.amazon.awssdk.regions.Region;

import java.util.Map;

@Configuration
public class DatabaseConfig {

    @Bean
    public DataSource dataSource() throws Exception {

        SecretsManagerClient client = SecretsManagerClient.builder()
                .region(Region.US_EAST_1) // change if different
                .build();

        GetSecretValueRequest request = GetSecretValueRequest.builder()
                .secretId("prod/festorg/db")
                .build();

        String secret = client.getSecretValue(request).secretString();

        ObjectMapper mapper = new ObjectMapper();
        Map<String, String> secretMap = mapper.readValue(secret, Map.class);

        String username = secretMap.get("username");
        String password = secretMap.get("password");
        String host = secretMap.get("host");
        String port = secretMap.get("port");
        String dbname = secretMap.get("dbname");

        String url = "jdbc:mysql://" + host + ":" + port + "/" + dbname;

        HikariDataSource ds = new HikariDataSource();
        ds.setJdbcUrl(url);
        ds.setUsername(username);
        ds.setPassword(password);
        ds.setDriverClassName("com.mysql.cj.jdbc.Driver");

        return ds;
    }
}

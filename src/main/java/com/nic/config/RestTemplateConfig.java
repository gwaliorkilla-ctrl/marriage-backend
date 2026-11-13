package com.nic.config;

import org.apache.hc.client5.http.auth.AuthScope;
import org.apache.hc.client5.http.auth.UsernamePasswordCredentials;
import org.apache.hc.client5.http.impl.auth.BasicCredentialsProvider;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTemplateConfig {

    @Value("${ssrs.username}")
    private String username;

    @Value("${ssrs.password}")
    private String password;

    @Bean
    public RestTemplate restTemplate() {
        // 1. Set up credentials provider for your local machine/domain
        BasicCredentialsProvider credentialsProvider = new BasicCredentialsProvider();
        
        // AuthScope.ANY means these credentials apply to any host/port (like localhost)
        credentialsProvider.setCredentials(
                new AuthScope(null, -1), 
                new UsernamePasswordCredentials(username, password.toCharArray())
        );

        // 2. Build the HttpClient with the credentials provider
        CloseableHttpClient httpClient = HttpClients.custom()
                .setDefaultCredentialsProvider(credentialsProvider)
                .build();

        // 3. Wrap it into a Spring RequestFactory
        HttpComponentsClientHttpRequestFactory requestFactory = 
                new HttpComponentsClientHttpRequestFactory(httpClient);

        // 4. Return the fully authenticated RestTemplate
        return new RestTemplate(requestFactory);
    }
}
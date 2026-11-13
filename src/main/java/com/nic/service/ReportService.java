package com.nic.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class ReportService {

    @Value("${ssrs.report.server.url}")
    private String reportServerUrl;

    @Value("${ssrs.report.path}")
    private String reportBasePath;

    @Autowired
    private RestTemplate restTemplate; // Injects the authenticated RestTemplate

    public byte[] fetchReportPdf(String reportName, Map<String, Object> parameters) {
        try {
            String normalizedBasePath = reportBasePath.endsWith("/") ? reportBasePath : reportBasePath + "/";
            String fullReportPath = normalizedBasePath + reportName;

            StringBuilder targetUrlBuilder = new StringBuilder();
            targetUrlBuilder.append(reportServerUrl)
                          .append("?")
                          .append(fullReportPath)
                          .append("&rs:Format=PDF");

            if (parameters != null && !parameters.isEmpty()) {
                for (Map.Entry<String, Object> entry : parameters.entrySet()) {
                    targetUrlBuilder.append("&")
                                  .append(entry.getKey())
                                  .append("=")
                                  .append(entry.getValue());
                }
            }

            String finalUrl = targetUrlBuilder.toString();

            // This call will now successfully pass your Windows credentials
            ResponseEntity<byte[]> response = restTemplate.exchange(
                    finalUrl,
                    HttpMethod.GET,
                    null,
                    byte[].class
            );

            return response.getBody();

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to generate report from SSRS: " + e.getMessage());
        }
    }
}
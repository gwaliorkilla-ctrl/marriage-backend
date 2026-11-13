package com.nic.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.nic.service.ReportService;

import java.util.Map;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    @Autowired
    private ReportService reportService;

    /**
     * Request Body Example:
     * {
     *   "reportName": "SalesSummary",
     *   "parameters": {
     *     "StartDate": "2026-01-01",
     *     "EndDate": "2026-11-04"
     *   }
     * }
     */
    @PostMapping("/download")
    public ResponseEntity<byte[]> downloadReport(@RequestBody ReportRequestDTO request) {
        try {
            // 1. Fetch PDF bytes from service using dynamic report name and parameters
            byte[] pdfBytes = reportService.fetchReportPdf(request.getReportName(), request.getParameters());

            // 2. Wrap bytes into a downloadable PDF response
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDisposition(ContentDisposition.inline()
                    .filename(request.getReportName() + ".pdf")
                    .build());

            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
}

/**
 * DTO to map the incoming JSON request cleanly
 */
class ReportRequestDTO {
    private String reportName;
    private Map<String, Object> parameters;

    // Getters and Setters
    public String getReportName() {
        return reportName;
    }

    public void setReportName(String reportName) {
        this.reportName = reportName;
    }

    public Map<String, Object> getParameters() {
        return parameters;
    }

    public void setParameters(Map<String, Object> parameters) {
        this.parameters = parameters;
    }
}
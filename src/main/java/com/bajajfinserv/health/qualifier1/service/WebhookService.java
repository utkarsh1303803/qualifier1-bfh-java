package com.bajajfinserv.health.qualifier1.service;

import com.bajajfinserv.health.qualifier1.model.FinalQueryRequest;
import com.bajajfinserv.health.qualifier1.model.RegistrationRequest;
import com.bajajfinserv.health.qualifier1.model.WebhookResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WebhookService {
    
    private static final Logger logger = LoggerFactory.getLogger(WebhookService.class);
    
    @Value("${student.name}")
    private String studentName;
    
    @Value("${student.regNo}")
    private String studentRegNo;
    
    @Value("${student.email}")
    private String studentEmail;
    
    @Value("${api.base.url}")
    private String apiBaseUrl;
    
    private final RestTemplate restTemplate;
    
    // SQL Query for Question 1 (Odd regNo)
    private static final String SQL_QUERY = 
        "SELECT p.AMOUNT AS SALARY, " +
        "CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) AS NAME, " +
        "TIMESTAMPDIFF(YEAR, e.DOB, CURDATE()) AS AGE, " +
        "d.DEPARTMENT_NAME " +
        "FROM PAYMENTS p " +
        "JOIN EMPLOYEE e ON p.EMP_ID = e.EMP_ID " +
        "JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID " +
        "WHERE DAY(p.PAYMENT_TIME) <> 1 " +
        "ORDER BY p.AMOUNT DESC " +
        "LIMIT 1;";
    
    public WebhookService() {
        this.restTemplate = new RestTemplate();
    }
    
    /**
     * Registers student and retrieves webhook URL and access token
     */
    public WebhookResponse registerStudent() {
        try {
            String registrationUrl = apiBaseUrl + "/generateWebhook/JAVA";
            logger.info("Registering student at: {}", registrationUrl);
            
            RegistrationRequest request = new RegistrationRequest(
                studentName, 
                studentRegNo, 
                studentEmail
            );
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<RegistrationRequest> entity = new HttpEntity<>(request, headers);
            
            ResponseEntity<WebhookResponse> response = restTemplate.postForEntity(
                registrationUrl, 
                entity, 
                WebhookResponse.class
            );
            
            WebhookResponse webhookResponse = response.getBody();
            
            if (webhookResponse != null) {
                logger.info("Registration successful. Webhook URL received.");
                return webhookResponse;
            } else {
                throw new RuntimeException("Empty response from registration endpoint");
            }
            
        } catch (Exception e) {
            logger.error("Failed to register student: {}", e.getMessage(), e);
            throw new RuntimeException("Registration failed", e);
        }
    }
    
    /**
     * Submits the final SQL query to the webhook URL
     */
    public void submitFinalQuery(String webhookUrl, String accessToken) {
        try {
            logger.info("Submitting final query to webhook: {}", webhookUrl);
            logger.info("SQL Query: {}", SQL_QUERY);
            
            FinalQueryRequest queryRequest = new FinalQueryRequest(SQL_QUERY);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(accessToken);
            
            HttpEntity<FinalQueryRequest> entity = new HttpEntity<>(queryRequest, headers);
            
            ResponseEntity<String> response = restTemplate.postForEntity(
                webhookUrl, 
                entity, 
                String.class
            );
            
            logger.info("Submission successful. Response: {}", response.getBody());
            logger.info("Status Code: {}", response.getStatusCode());
            
        } catch (Exception e) {
            logger.error("Failed to submit final query: {}", e.getMessage(), e);
            throw new RuntimeException("Query submission failed", e);
        }
    }
}

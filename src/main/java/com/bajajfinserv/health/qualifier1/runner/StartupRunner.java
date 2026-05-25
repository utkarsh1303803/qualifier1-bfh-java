package com.bajajfinserv.health.qualifier1.runner;

import com.bajajfinserv.health.qualifier1.model.WebhookResponse;
import com.bajajfinserv.health.qualifier1.service.WebhookService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {
    
    private static final Logger logger = LoggerFactory.getLogger(StartupRunner.class);
    
    private final WebhookService webhookService;
    
    public StartupRunner(WebhookService webhookService) {
        this.webhookService = webhookService;
    }
    
    @Override
    public void run(String... args) {
        logger.info("=== Bajaj Finserv Health Qualifier 1 - Starting ===");
        
        try {
            // Step 1: Register and get webhook details
            logger.info("Step 1: Registering student...");
            WebhookResponse webhookResponse = webhookService.registerStudent();
            
            String webhookUrl = webhookResponse.getWebhookUrl();
            String accessToken = webhookResponse.getAccessToken();
            
            logger.info("Webhook URL: {}", webhookUrl);
            logger.info("Access Token received: {}...", 
                accessToken != null && accessToken.length() > 10 
                    ? accessToken.substring(0, 10) 
                    : "N/A");
            
            // Step 2: Submit final SQL query
            logger.info("Step 2: Submitting final SQL query...");
            webhookService.submitFinalQuery(webhookUrl, accessToken);
            
            logger.info("=== Process completed successfully ===");
            
        } catch (Exception e) {
            logger.error("=== Process failed: {} ===", e.getMessage(), e);
            System.exit(1);
        }
    }
}

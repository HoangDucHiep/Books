package com.example.spring_boot_app_demo.spring_boot_app_demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.boot.context.event.*;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.web.client.RestTemplate;

@Component
public class ApplicationEventListener {
    private static final Logger logger = LoggerFactory.getLogger(ApplicationEventListener.class);
    
    private final RestTemplate restTemplate = new RestTemplate();

    // Lắng nghe ApplicationStartingEvent
    @EventListener
    public void onApplicationStarting(ApplicationStartingEvent event) {
        logger.info("Ứng dụng đang khởi động...");
    }

    // Lắng nghe ApplicationEnvironmentPreparedEvent
    @EventListener
    public void onApplicationEnvironmentPrepared(ApplicationEnvironmentPreparedEvent event) {
        logger.info("Environment đã sẵn sàng: {}", event.getEnvironment().getProperty("spring.datasource.url"));
    }

    // Lắng nghe ApplicationContextInitializedEvent
    @EventListener
    public void onApplicationContextInitialized(ApplicationContextInitializedEvent event) {
        logger.info("ApplicationContext đã được khởi tạo.");
    }

    // Lắng nghe ApplicationPreparedEvent
    @EventListener
    public void onApplicationPrepared(ApplicationPreparedEvent event) {
        logger.info("ApplicationContext đã tải định nghĩa bean.");
    }

    // Lắng nghe ContextRefreshedEvent
    @EventListener
    public void onContextRefreshed(ContextRefreshedEvent event) {
        logger.info("ApplicationContext đã được làm mới.");
    }

    // Lắng nghe ApplicationStartedEvent
    @EventListener
    public void onApplicationStarted(ApplicationStartedEvent event) {
        logger.info("Ứng dụng đã khởi động, sẵn sàng trước khi chạy Runner.");
        // Ví dụ: Tạo admin user mặc định
    }

    // Lắng nghe ApplicationReadyEvent
    @EventListener
    public void onApplicationReady(ApplicationReadyEvent event) {
        logger.info("Ứng dụng đã sẵn sàng xử lý yêu cầu!");
        // Gọi API bên ngoài để thông báo ứng dụng đã sẵn sàng
        String response = restTemplate.getForObject("https://api.thecatapi.com/v1/images/search", String.class);
        logger.info("Kết quả từ API: {}", response);
    }

    // Lắng nghe ApplicationFailedEvent
    @EventListener
    public void onApplicationFailed(ApplicationFailedEvent event) {
        logger.error("Ứng dụng khởi động thất bại: {}", event.getException().getMessage());
        // Ví dụ: Gửi email thông báo lỗi
    }
}
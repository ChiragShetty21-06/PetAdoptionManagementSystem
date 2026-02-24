package com.petadoption.frontend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import feign.RequestInterceptor;
import jakarta.servlet.http.HttpServletRequest;

@Configuration
public class FeignConfig {

    public static final String AUTH_HEADER = "Authorization";
    public static final String ROLE_HEADER = "Role";

    @Bean
    public RequestInterceptor requestInterceptor() {
        return template -> {
            try {
                ServletRequestAttributes attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
                if (attrs != null) {
                    HttpServletRequest request = attrs.getRequest();
                    if (request != null && request.getSession(false) != null) {
                        String token = (String) request.getSession().getAttribute("token");
                        String role = (String) request.getSession().getAttribute("role");
                        if (token != null) {
                            template.header(AUTH_HEADER, token);
                        }
                        if (role != null) {
                            template.header(ROLE_HEADER, role);
                        }
                    }
                }
            } catch (Exception ignored) {
            }
        };
    }
}

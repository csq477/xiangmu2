package com.counselor.qualify.config;

import com.counselor.qualify.security.JwtProperties;
import com.counselor.qualify.security.AdminProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties({JwtProperties.class, AdminProperties.class})
public class JwtConfig {}

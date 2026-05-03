package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // 密码加密（必须）
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // 安全配置核心
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // 关闭跨域防护，否则接口访问失败
                .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin())) // H2控制台必须
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/register").permitAll() // 放行注册
                        .requestMatchers("/login").permitAll()    // 放行登录
                        .requestMatchers("/h2-console/**").permitAll() // 放行H2数据库
                        .anyRequest().authenticated() // 其他所有接口需要登录
                );

        return http.build();
    }
}
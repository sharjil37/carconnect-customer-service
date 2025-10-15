//package com.carconnect.customer.config;
//
//import com.carconnect.customer.config.JwtAuthFilter;
//import com.carconnect.customer.util.JWTUtil;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
//
//@Configuration
//public class SecurityConfig {
//
//    private final JWTUtil jwtUtil;
//
//    public SecurityConfig(JWTUtil jwtUtil) {
//        this.jwtUtil = jwtUtil;
//    }
//
//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http
//            .csrf(csrf -> csrf.disable())
//            .authorizeHttpRequests(auth -> auth
//                .requestMatchers("/actuator/**", "/public/**").permitAll() // optional
//                .anyRequest().authenticated()
//            )
//            .addFilterBefore(new JwtAuthFilter(jwtUtil), UsernamePasswordAuthenticationFilter.class)
//            .httpBasic(Customizer.withDefaults());
//        return http.build();
//    }
//}

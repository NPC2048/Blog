package com.liangyuelong.blog.config.security;

import com.liangyuelong.blog.config.security.login.BlogAuthenticationTokenFilter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.web.cors.CorsConfigurationSource;

/**
 * Spring Security 配置（Spring Security 7 / Spring Boot 4）
 *
 * @author yuelong.liang
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity(securedEnabled = true)
@Slf4j
public class SpringSecurityConfig {

    private final BlogAuthenticationTokenFilter blogAuthenticationTokenFilter;

    private final CorsConfigurationSource corsConfigurationSource;

    public SpringSecurityConfig(BlogAuthenticationTokenFilter blogAuthenticationTokenFilter,
                                CorsConfigurationSource corsConfigurationSource) {
        this.blogAuthenticationTokenFilter = blogAuthenticationTokenFilter;
        this.corsConfigurationSource = corsConfigurationSource;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        AuthenticationEntryPoint authenticationEntryPoint = (request, response, e) -> {
            if (e instanceof BadCredentialsException || e instanceof UsernameNotFoundException) {
                response.setStatus(BlogHttpStatusConstant.ERROR_USERNAME_PASSWORD);
            } else {
                response.setStatus(HttpStatus.UNAUTHORIZED.value());
            }
        };
        AccessDeniedHandler accessDeniedHandler = (request, response, e) -> {
            response.setStatus(HttpStatus.FORBIDDEN.value());
        };
        http.csrf(AbstractHttpConfigurer::disable)
                // 启用跨域访问
                .cors(cors -> cors.configurationSource(corsConfigurationSource))
                // 认证失败处理
                .httpBasic(hb -> hb.authenticationEntryPoint(authenticationEntryPoint))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/user/**").hasAnyRole("USER")
                        .requestMatchers("/manage/**").hasAnyRole("MANAGER")
                        .requestMatchers("/users").hasAnyRole("ADMIN")
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        // 其余的 url 都不需要授权访问
                        .anyRequest().permitAll())
                .logout(logout -> logout.permitAll()
                        .logoutSuccessHandler((request, response, authentication) ->
                                log.info("退出登录: {}", authentication)))
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint(authenticationEntryPoint)
                        .accessDeniedHandler(accessDeniedHandler))
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterAt(blogAuthenticationTokenFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }
}

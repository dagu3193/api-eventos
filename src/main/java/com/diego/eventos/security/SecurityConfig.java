package com.diego.eventos.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Deshabilitamos CSRF temporalmente ya que vamos a trabajar con JWT u otro esquema stateless
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                // Dejamos acceso temporal para probar el CRUD aislado
                .requestMatchers("/api/eventos/**").permitAll()
                // Al integrarnos con el microservicio de Autenticación, las líneas anteriores podrían cambiarse a:
                // .requestMatchers(HttpMethod.GET, "/api/eventos/**").permitAll()
                // .requestMatchers(HttpMethod.POST, "/api/eventos/**").hasAuthority("ADMIN") // Ejemplo
                .anyRequest().authenticated()
            );

            // Ejemplo de inyección del filtro de JWT cuando esté listo el microservicio de autenticación:
            // .addFilterBefore(jwtAuthorizationFilter(), UsernamePasswordAuthenticationFilter.class)

        return http.build();
    }

    /*
     * Aquí abajo podrías colocar un filtro custom de JWT cuando
     * llegue el momento de integrarte con el microservicio de Jiménez.
     *
     * @Bean
     * public JwtAuthorizationFilter jwtAuthorizationFilter() {
     *     return new JwtAuthorizationFilter();
     * }
     */

}

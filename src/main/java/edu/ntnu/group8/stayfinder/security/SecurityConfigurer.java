package edu.ntnu.group8.stayfinder.security;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfigurer {
  @Autowired
  private UserDetailsService userDetailsService;

  @Autowired
  private JwtRequestFilter jwtRequestFilter;


  @Autowired
  protected void configureAuthentication(AuthenticationManagerBuilder auth) throws Exception {
    auth.userDetailsService(userDetailsService);
  }


  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
      // Disable CSRF - CORS pre-flight requests still need to be allowed
      .csrf(AbstractHttpConfigurer::disable)
      // Enable CORS
      .cors(cors -> cors.configurationSource(request -> {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowCredentials(true);
        config.addAllowedOrigin("http://localhost:63342");
        // Allow your frontend's origin
        config.addAllowedOrigin("http://localhost:63343");
        config.addAllowedOrigin("http://localhost:63341");
        config.addAllowedMethod("*"); // Allow all HTTP methods (GET, POST, PUT, DELETE, etc.)
        config.addAllowedHeader("*");
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));// Allow all headers
        return config;
      }))
      // Disable CSRF and CORS checks. Without this it will be hard to make automated tests.
      // Authentication and signup are accessible for everyone
      // Configure authorization for your endpoints
      .authorizeHttpRequests(auth -> auth
        // Public endpoints
        .requestMatchers(HttpMethod.GET, "/api/viewed-hotels/**").permitAll()
        .requestMatchers(HttpMethod.GET, "/api/amenities/**").permitAll()
        .requestMatchers("/api/authenticate").permitAll()
        .requestMatchers("/api/signup").permitAll()

        // Admin-only endpoints
        .requestMatchers(HttpMethod.POST, "/api/amenities/**").hasRole("ADMIN")
        .requestMatchers(HttpMethod.PUT, "/api/amenities/**").hasRole("ADMIN")
        .requestMatchers(HttpMethod.DELETE, "/api/amenities/**").hasRole("ADMIN")

        // CORS preflight
        .requestMatchers(HttpMethod.OPTIONS).permitAll()

        // Everything else
        .anyRequest().permitAll()

      )
      // Enable stateless session policy
      .sessionManagement(session ->
        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
      )
      // Enable our JWT authentication filter
      .addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class);

    return http.build();
  }

  @Bean
  public AuthenticationManager authenticationManager(AuthenticationConfiguration config)
    throws Exception {
    return config.getAuthenticationManager();
  }

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }
}

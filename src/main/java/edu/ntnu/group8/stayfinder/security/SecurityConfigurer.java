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

/**
 * Security configuration class for the application.
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfigurer {
  @Autowired
  private UserDetailsService userDetailsService;

  @Autowired
  private JwtRequestFilter jwtRequestFilter;

  /**
   * Configure the authentication manager with the user details service.
   *
   * @param auth the AuthenticationManagerBuilder object
   * @throws Exception if an error occurs during configuration
   */
  @Autowired
  protected void configureAuthentication(AuthenticationManagerBuilder auth) throws Exception {
    auth.userDetailsService(userDetailsService);
  }

  /**
   * Configure the security filter chain for the application.
   *
   * @param http the HttpSecurity object
   * @return the SecurityFilterChain object
   * @throws Exception if an error occurs during configuration
   */
  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
      // Disable CSRF - CORS pre-flight requests still need to be allowed
      .csrf(AbstractHttpConfigurer::disable)
      // Enable CORS
      .cors(cors -> cors.configurationSource(request -> {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowCredentials(true);

        // Allow from your frontend domain
        config.addAllowedOrigin("https://stayfinder.gaasdal.net");

        // Allow local dev from typical ports
        config.addAllowedOrigin("http://localhost:63342");
        config.addAllowedOrigin("http://localhost:63343");
        config.addAllowedOrigin("http://localhost:5500");
        config.addAllowedOrigin("http://127.0.0.1:5500");

        // Allow from any localhost port (more flexible)
        config.addAllowedOriginPattern("http://localhost:*");
        config.addAllowedOriginPattern("http://127.0.0.1:*");

        config.addAllowedHeader("*");
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        return config;
      }))

      // Configure authorization for endpoints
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

  /**
   * Authentication manager bean.
   *
   * @param config configuration
   * @return authentication manager
   * @throws Exception if an error occurs during configuration
   */
  @Bean
  public AuthenticationManager authenticationManager(AuthenticationConfiguration config)
      throws Exception {
    return config.getAuthenticationManager();
  }

  /**
   * Password encoder bean.
   *
   * @return password encoder
   */
  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }
}

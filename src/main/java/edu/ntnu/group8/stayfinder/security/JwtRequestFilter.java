package edu.ntnu.group8.stayfinder.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Enumeration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * A filter that is applied to all HTTP requests and checks for a valid JWT token.
 * It is only applied once per request and retrieves the user details from the userDetailsService.
 * If the token is valid, the user is authenticated using jwt tokens.
 *
 */
@Component
public class JwtRequestFilter extends OncePerRequestFilter {
  private static final Logger logger = LoggerFactory.getLogger(JwtRequestFilter.class);
  private UserDetailsService userDetailsService;
  private JwtUtil jwtUtil;

  /**
   * Constructor for JwtRequestFilter.
   */
  public JwtRequestFilter(UserDetailsService userDetailsService, JwtUtil jwtUtil) {
    this.userDetailsService = userDetailsService;
    this.jwtUtil = jwtUtil;
  }

  /**
   * Filter method that checks for a valid JWT token in the request header.
   *
   * @param request the HTTP request
   * @param response the HTTP response
   * @param filterChain the filter chain
   */
  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                  FilterChain filterChain)
      throws jakarta.servlet.ServletException, java.io.IOException {

    logger.debug("Request Path: {}", request.getServletPath());

    // Log all request headers
    Enumeration<String> headerNames = request.getHeaderNames();
    while (headerNames.hasMoreElements()) {
      String headerName = headerNames.nextElement();
      logger.debug("Header: {} = {}", headerName, request.getHeader(headerName));
    }

    final String authorizationHeader = request.getHeader("Authorization");

    if (authorizationHeader == null) {
    } else {
      logger.debug(" Authorization Header received: {}", authorizationHeader);
    }

    // Proceed with the normal JWT validation
    try {
      String email = null;
      String jwt = null;

      if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
        jwt = authorizationHeader.substring(7);
        email = jwtUtil.extractUsername(jwt);
        logger.debug("Extracted email: {}", email);
      }

      if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {
        UserDetails userDetails = this.userDetailsService.loadUserByUsername(email);
        if (jwtUtil.validateToken(jwt, userDetails)) {
          UsernamePasswordAuthenticationToken authToken =
              new UsernamePasswordAuthenticationToken(userDetails, null,
              userDetails.getAuthorities());
          authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
          SecurityContextHolder.getContext().setAuthentication(authToken);
          logger.info(" Authentication set for user: {}", email);
        } else {
          logger.warn(" JWT token validation failed!");
        }
      }
    } catch (Exception e) {
      logger.error(" Error in JWT authentication: {}", e.getMessage());
    }

    filterChain.doFilter(request, response);
  }
}

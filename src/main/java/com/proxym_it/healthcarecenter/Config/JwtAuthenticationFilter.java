package com.proxym_it.healthcarecenter.Config;

import com.proxym_it.healthcarecenter.Model.Doctor;
import com.proxym_it.healthcarecenter.Model.Patient;
import com.proxym_it.healthcarecenter.Services.DoctorDetailsServiceImpl;
import com.proxym_it.healthcarecenter.Services.JwtService;
import com.proxym_it.healthcarecenter.Services.PatientDetailsServiceImpl;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtService jwtService;
    private final PatientDetailsServiceImpl patientDetailsService;
    private final DoctorDetailsServiceImpl doctorDetailsService;
    private static final Logger logger = LoggerFactory.getLogger(JwtAuthenticationFilter.class);

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        final String authHeader = request.getHeader("Authorization");
        String jwt;
        String email;
        String role;

        logger.debug("JwtAuthenticationFilter is called");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            logger.debug("No JWT token found in the request header");
            filterChain.doFilter(request, response);
            return;
        }

        jwt = authHeader.substring(7);
        email = jwtService.extractEmail(jwt);
        role= jwtService.extractRole(jwt);

        logger.debug("JWT Token: {}", jwt);
        logger.debug("Extracted Email: {}", email);

        if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            if(role.equals("PATIENT")) {
                Patient patientDetails=patientDetailsService.loadUserByUsername(email);

                if (jwtService.isTokenValid(jwt, patientDetails)) {
                    UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                            patientDetails, null, patientDetails.getAuthorities());
                    authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                    logger.debug("Authenticated user: {}", email);
                } else {
                logger.debug("JWT token is not valid");
                }
            } else if (role.equals("HEALTHCARE_PROVIDER")){
                Doctor doctorDetails=doctorDetailsService.loadUserByUsername(email);

                if (jwtService.isTokenValid(jwt, doctorDetails)) {
                    UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                            doctorDetails, null, doctorDetails.getAuthorities());
                    authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                    logger.debug("Authenticated user: {}", email);
                } else {
                    logger.debug("JWT token is not valid");
                }
            }
        }
            else {
            logger.debug("Email not found or user already authenticated");
        }

        filterChain.doFilter(request, response);
    }
}

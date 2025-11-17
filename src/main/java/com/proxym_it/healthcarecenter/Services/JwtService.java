package com.proxym_it.healthcarecenter.Services;

import com.proxym_it.healthcarecenter.Model.Doctor;
import com.proxym_it.healthcarecenter.Model.Patient;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;


@Service
public class JwtService {
     @Value("${jwt.secret}")
    private  String secret_Key;
    @Value("${jwt.expiration}")
    private String exp_time;

    public String extractEmail(String token){
        Claims claims=extractAllClaims(token);
        return (String) claims.get("email");
    }
    public String extractRole(String token){
        Claims claims = extractAllClaims(token);
        return (String) claims.get("role");
    }
    public long extractId(String token) {
        Claims claims = extractAllClaims(token);
        Integer id = (Integer) claims.get("id");
        return id.longValue();
    }


    public <T> T extractClaim(String token , Function<Claims,T> claimsResolver){
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }
    public String generateToken(Map<String, Object> extraClaims, Patient patient) {
        extraClaims.put("id", patient.getId());
        extraClaims.put("email", patient.getEmail());
        extraClaims.put("username", patient.getUsername());
        extraClaims.put("role",patient.getRole());

        return Jwts
                .builder()
                .setClaims(extraClaims)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + Long.parseLong(exp_time.trim())))
                .signWith(getSignInKey(), SignatureAlgorithm.HS256)
                .compact();
    }
    public String generateToken(Map<String, Object> extraClaims, Doctor doctor) {
        extraClaims.put("id", doctor.getId());
        extraClaims.put("email", doctor.getEmail());
        extraClaims.put("username", doctor.getUsername());
        extraClaims.put("role",doctor.getRole());

        return Jwts
                .builder()
                .setClaims(extraClaims)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + Long.parseLong(exp_time.trim())))
                .signWith(getSignInKey(), SignatureAlgorithm.HS256)
                .compact();
    }
    public String generateToken(Patient patient){
        return generateToken(new HashMap<>(),patient);
    }
    public String generateToken(Doctor doctor){
        return generateToken(new HashMap<>(),doctor);
    }
    public boolean isTokenValid(String token, Patient patient){
        final String email = extractEmail(token);
        return (email.equals(patient.getEmail()) && !isTokenExpired(token));
    }
    public boolean isTokenValid(String token, Doctor doctor){
        final String email = extractEmail(token);
        return (email.equals(doctor.getEmail()) && !isTokenExpired(token));
    }

    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser().setSigningKey(getSignInKey()).build().parseClaimsJws(token).getBody();
    }
    private Key getSignInKey(){
        byte[] keyBytes = Decoders.BASE64.decode(secret_Key);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}

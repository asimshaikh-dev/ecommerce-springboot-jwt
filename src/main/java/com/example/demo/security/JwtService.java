package com.example.demo.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

	private final String secretKey= "mySecretKeyForJwtAuthentication12345678901234567890";
	
	private final SecretKey key= Keys.hmacShaKeyFor(secretKey.getBytes());
	
	public String generateToken(String username) {
		
		return Jwts.builder()
				.subject(username)
				.issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis()+1000 * 60 * 60))
				.signWith(key)
				.compact();
	}
	
	public String extractUserName(String token) {
		return Jwts.parser()
				.verifyWith(key)
				.build()
				.parseSignedClaims(token)
				.getPayload()
				.getSubject()
				;
	}
	
	 public boolean isTokenValid(String token, String username) {

	        String extractedUsername = extractUserName(token);

	        return extractedUsername.equals(username)
	                && !isTokenExpired(token);
	    }

	    private boolean isTokenExpired(String token) {

	        Date expiration = Jwts.parser()
	                .verifyWith(key)
	                .build()
	                .parseSignedClaims(token)
	                .getPayload()
	                .getExpiration();

	        return expiration.before(new Date());
	    }
}

package webshop.services;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;


@Service
public class JwtService {


	    @Value("${jwt.secret}")
	    private String jwtSecret;
	    
	    @Value("${jwt.expiration}")
	    private int jwtExpirationMs;
	    
	    private SecretKey key;
	  
	    
	   
	    public void initKey() {
	        this.key = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
	    }
	    
	    
	    // Generate JWT token
	    public String generateToken(String username) {
	    	System.out.println(username);
	    
	    	this.initKey();	    	
	        return Jwts.builder()
	                .setSubject(username)
	                .setIssuedAt(new Date())
	                .setExpiration(new Date((new Date()).getTime() + jwtExpirationMs))
	                .signWith(this.key, SignatureAlgorithm.HS256)
	                .compact();
	    }
	    
	    
	    // Get username from JWT token
	    public String getUsernameFromToken(String token) {
	        return Jwts.parserBuilder()
	                .setSigningKey(key).build()
	                .parseClaimsJws(token)
	                .getBody()
	                .getSubject();
	    }
	    
	    
	    // Validate JWT token
	    public boolean validateJwtToken(String token) {
	        try {
	            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
	            return true;
	        } catch (SecurityException e) {
	            System.out.println("Invalid JWT signature: " + e.getMessage());
	        } catch (MalformedJwtException e) {
	            System.out.println("Invalid JWT token: " + e.getMessage());
	        } catch (IllegalArgumentException e) {
	            System.out.println("JWT claims string is empty: " + e.getMessage());
	        }
	        return false;
	    }
	    
	    
	    private Claims getTokenBody(String token) {
	        try {
	          return  Jwts
	        	  .parserBuilder()
	              .setSigningKey(key)
	              .build()
	              .parseClaimsJws(token)
	              .getBody();
	        } catch (SignatureException | ExpiredJwtException e) { // Invalid signature or expired token
	          throw new AccessDeniedException("Access denied: " + e.getMessage());
	        }
	      }
	    
	    
	    private boolean isTokenExpired(String token) {
	        Claims claims = getTokenBody(token);
	        return claims.getExpiration().before(new Date());
	    }
	
}

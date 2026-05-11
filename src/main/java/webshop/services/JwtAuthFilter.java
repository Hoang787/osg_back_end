package webshop.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@Component
public class JwtAuthFilter extends OncePerRequestFilter  {


	    @Autowired
	    private JwtService jwtUtils;
	    
	    @Autowired
	    private CustomerDetailsService userDetailsService;
	    
	    
	    @Override
	    protected void doFilterInternal(
	            HttpServletRequest request,
	            HttpServletResponse response,
	            FilterChain filterChain
	    ) throws ServletException, java.io.IOException {
	       
	    	try {
	        	
	            String jwt = parseJwt(request);
	            
	            if (jwt != null && jwtUtils.validateJwtToken(jwt)) {
	            	
	                String username = jwtUtils.getUsernameFromToken(jwt);
	                UserDetails userDetails = userDetailsService.loadUserByUsername(username);
	                
	                UsernamePasswordAuthenticationToken authentication =
	                        new UsernamePasswordAuthenticationToken(
	                                userDetails,
	                                null,
	                                userDetails.getAuthorities()
	                        );
	                
	                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
	                SecurityContext sc = SecurityContextHolder.getContext();
	                		        sc.setAuthentication(authentication);
	                
	                HttpSession session = request.getSession(true);
	                session.setAttribute("SPRING_SECURITY_CONTEXT", sc);
	            }
	        }
	    	catch (Exception e) {
	            System.out.println("Cannot set user authentication: " + e);
	        }
	        filterChain.doFilter(request, response);
	    }
	    
	    
	    private String parseJwt(HttpServletRequest request) {
	        String headerAuth = request.getHeader("Authorization");
	        if (headerAuth != null && headerAuth.startsWith("Bearer ")) {
	            return headerAuth.substring(7);
	        }
	        return null;
	    }
	
}

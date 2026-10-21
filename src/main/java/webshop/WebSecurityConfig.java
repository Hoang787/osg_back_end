package webshop;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import webshop.services.AuthEntryPointJwt;
import webshop.services.JwtAuthFilter;


@Configuration
public class WebSecurityConfig {

	
	    
	    @Autowired
	    private AuthEntryPointJwt unauthorizedHandler;
	    
	    
	    @Bean
	    JwtAuthFilter authenticationJwtTokenFilter() {
	        return new JwtAuthFilter();
	    }
	    	
	    
	    @Bean
	    public AuthenticationManager authenticationManager(
	            AuthenticationConfiguration authenticationConfiguration
	    ) throws Exception {
	        return authenticationConfiguration.getAuthenticationManager();
	    }
	    
	       
	    @Bean
	    public PasswordEncoder passwordEncoder() {
	        return new BCryptPasswordEncoder();
	    }
	    
	    
	    @Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	       
	            http
	                .csrf(csrf -> csrf.disable()) 
	                .cors(cors -> cors.configurationSource(request -> {
	                    CorsConfiguration configuration = new CorsConfiguration();
	                    configuration.setAllowedOrigins(Arrays.asList("http://localhost:4200", "https://ww2.osgeurope.com", "172.28.23.10:4200"));
	                    configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE"));
	                    configuration.setAllowedHeaders(Arrays.asList("*"));
	                    	return configuration;		                    
	                     })
	                )
	                .exceptionHandling(exceptionHandling ->
	                        exceptionHandling.authenticationEntryPoint(unauthorizedHandler)
	                )
	                .sessionManagement(sessionManagement ->
	                        sessionManagement.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
	                )
	                .authorizeHttpRequests(authorizeRequests ->
	                        authorizeRequests
	                                .requestMatchers("/**", "/api/test/all").permitAll()); 
	                
	            
	        // Add the JWT Token filter before the UsernamePasswordAuthenticationFilter
	        http.addFilterBefore(authenticationJwtTokenFilter(), UsernamePasswordAuthenticationFilter.class);
	        return http.build();
	    }
	    
	    
	
}

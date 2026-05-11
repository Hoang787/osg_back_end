package webshop.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import webshop.models.Users;
import webshop.repositories.UserRepository;
import webshop.services.JwtService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	

	    @Autowired
	    private AuthenticationManager authenticationManager;
	  
	    @Autowired
	    private UserRepository userRepository;
	  
	    @Autowired
	    private JwtService jwtUtils;
	   
	    
	    @PostMapping("/signin")
	    public String authenticateUser(@RequestBody Users user) {
	    	
	    	System.out.println(user.getUsername());
	        Authentication authentication = authenticationManager.authenticate(
	                new UsernamePasswordAuthenticationToken(
	                        user.getUsername(),
	                        user.getPassword()
	                )
	        );
	        
	       
	        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
	      
	        return jwtUtils.generateToken(userDetails.getUsername());
	    }
	    
	  
	    @PostMapping("/signup")
	    public String registerUser(@RequestBody Users user) {
	        if (userRepository.existsByUsername(user.getUsername())) {
	            return "Error: Username is already taken!";
	        }
	        // Create new user's account
	        Users newUser = new Users(
	              
	        );
	        userRepository.save(newUser);
	        return "User registered successfully!";
	    }
	    
	    

}

package com.aadiandjava.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.aadiandjava.service.CustomUserDetailsService;
import com.aadiandjava.service.JWTFIlter;

@Configuration
@EnableWebSecurity
public class Security {
	
	@Autowired
	CustomUserDetailsService customUserDetailsService;

	
	@Autowired
	JWTFIlter filter;
	
	@Bean
	public BCryptPasswordEncoder encoder()
	{
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public DaoAuthenticationProvider authManager()
	{
		DaoAuthenticationProvider provider=new DaoAuthenticationProvider(customUserDetailsService);
	    provider.setPasswordEncoder(encoder());
	    
	    return provider;
	}
	
	@Bean
	public AuthenticationManager authManager2(AuthenticationConfiguration auth)
	{
		return auth.getAuthenticationManager();
	}
	
	@Bean
	public SecurityFilterChain chain(HttpSecurity http)
	{
		
		http.csrf(csrf->csrf.disable());
		
		http.authorizeHttpRequests(auth->{
			auth.requestMatchers("/login").hasAnyRole("USER","ADMIN");
			auth.requestMatchers("/create","/authenticate").permitAll().anyRequest().authenticated();
		})//.httpBasic(Customizer.withDefaults())                    //it for postman
		//.formLogin(form->form.permitAll())
		.addFilterBefore(filter,
                UsernamePasswordAuthenticationFilter.class);
		
		return http.build();
	}
}

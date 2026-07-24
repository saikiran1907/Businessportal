package com.vcube.businessportalthym2.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	@Autowired
	private BusinessUserDetailsService businessUserDetailsService;

	@Bean
	UserDetailsService userDetailsService() {
		return businessUserDetailsService;
	}

	@Bean
	AuthenticationProvider authenticationProvider() {
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService());
		provider.setPasswordEncoder(passwordEncoder);
		return provider;
	}

	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http.csrf(csrf -> csrf.disable())
				.authorizeHttpRequests(auth -> auth
						.requestMatchers("/",
								"/login",
								"/signup", 
								"/register",
								"/css/**", 
								"/js/**",
								"/images/**")
						.permitAll().
						anyRequest().
						authenticated())

				.formLogin(login -> login

						.loginPage("/login")
						.loginProcessingUrl("/login")
						.defaultSuccessUrl("/dashboard", true)
						.failureUrl("/login?error=true")
						.permitAll())

				.logout(logout -> logout
						.logoutUrl("/logout")
						.logoutSuccessUrl("/login?logout=true")
						.permitAll())

				.httpBasic(Customizer.withDefaults());
		return http.build();
	}
}

package com.in28minutes.rest.webservices.restfulwebservices.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import static org.springframework.security.config.Customizer.withDefaults;


@Configuration
@EnableWebSecurity
public class SpringSecurityConfiguration {
   


    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
     
        //1. All requests should be authenticated
        http.authorizeHttpRequests(auth -> auth.anyRequest().authenticated());
        //2. If a request is not authenticated, a web page is shown, where the user can enter credentials
        http.httpBasic(withDefaults());

        //3. csrf disable
        //http.csrf().disable();  

        http.csrf(csrf -> csrf.disable());

        return http.build();
    }




}

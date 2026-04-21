package com.predio.luizdecamoes.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
public class SecurityConfig {
    @Bean
    public UserDetailsManager userDetailsManager(DataSource dataSource){
        JdbcUserDetailsManager jdbcUserDetailsManager = new JdbcUserDetailsManager(dataSource);
        jdbcUserDetailsManager.setUsersByUsernameQuery("select nome as username, senha as password, ativo as enabled from usuario where nome=?");
        jdbcUserDetailsManager.setAuthoritiesByUsernameQuery("select nome as username, cargo as role from cargo where nome=?");
        return jdbcUserDetailsManager;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception{
        httpSecurity.authorizeHttpRequests(configurer -> configurer
                        .requestMatchers("/").hasRole("sindico")
                        .anyRequest()
                        .authenticated())
                .formLogin(form -> form
                        .loginPage("/paginaLogin")
                        .loginProcessingUrl("/autenticar")
                        .defaultSuccessUrl("/moradores/lista", true)
                        .permitAll());
        return httpSecurity.build();
    }
}

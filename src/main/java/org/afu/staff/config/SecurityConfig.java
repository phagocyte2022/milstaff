package org.afu.staff.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authz -> authz
                        .requestMatchers("/personnel.zul").hasAnyRole("ADMIN", "MANAGER")
                        .requestMatchers("/militaryData.zul").hasAnyRole("ADMIN", "MANAGER")
                        .requestMatchers("/militaryUnit.zul").hasAnyRole("ADMIN", "MANAGER")
                        .requestMatchers("/presence.zul").hasAnyRole("ADMIN", "MANAGER")
                        .requestMatchers("/feeding.zul").hasAnyRole("ADMIN", "MANAGER")
                        .requestMatchers("/event.zul").hasAnyRole("ADMIN", "MANAGER")
                        .requestMatchers("/**").hasRole("USER") // fallback
                )
                .formLogin(form -> form
                        .loginPage("/login.zul")
                        .permitAll()
                )
                .logout(logout -> logout.permitAll())
                .csrf(csrf -> csrf.disable()); // disabled for now (ZK + AJAX can break otherwise)

        return http.build();
    }

    @Bean
    public UserDetailsService users(PasswordEncoder passwordEncoder) {
        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("admin_password"))
                .roles("ADMIN")
                .build();

        UserDetails manager = User.builder()
                .username("manager")
                .password(passwordEncoder.encode("manager_password"))
                .roles("MANAGER")
                .build();

        UserDetails user = User.builder()
                .username("user")
                .password(passwordEncoder.encode("user_password"))
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(admin, manager, user);
    }

//    @Bean
//    public PasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder();
//    }
    @Autowired
    private PasswordEncoder passwordEncoder;
}

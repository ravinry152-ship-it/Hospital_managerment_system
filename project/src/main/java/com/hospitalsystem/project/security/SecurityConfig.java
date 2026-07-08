package com.hospitalsystem.project.security;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // ១. បង្កើត PasswordEncoder សម្រាប់ធ្វើការ Hash លេខសម្ងាត់ (ច្បាប់បង្ខំរបស់ Spring Security)
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // ២. បង្កើតទិន្នន័យ User និងកំណត់ Role ទុកក្នុង Memory សម្រាប់តេស្ត
    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails user = User.withUsername("user")
                .password(passwordEncoder().encode("123"))
                .roles("USER") // សិទ្ធិជាបុគ្គលិក ឬអ្នកប្រើប្រាស់ទូទៅ
                .build();

        UserDetails admin = User.withUsername("admin")
                .password(passwordEncoder().encode("456"))
                .roles("ADMIN") // សិទ្ធិជាអ្នកគ្រប់គ្រង
                .build();

        return new InMemoryUserDetailsManager(user, admin);
    }

    // ៣. កំណត់សិទ្ធិចូលទៅកាន់ Endpoint នីមួយៗ

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        // ១. អនុញ្ញាតឱ្យទាំង USER និង ADMIN អាចធ្វើបានតែការ "GET" (មើលសៀវភៅ) តែប៉ុណ្ណោះ
                        .requestMatchers(HttpMethod.GET, "/library/**").hasAnyRole("USER", "ADMIN")

                        // ២. រាល់ការកែប្រែ បន្ថែម ឬលុប (POST, PUT, DELETE) គឺអនុញ្ញាតឱ្យតែ ADMIN តែម្នាក់គត់
                        .requestMatchers(HttpMethod.POST, "/library/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/library/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/library/**").hasRole("ADMIN")

                        // ផ្លូវសម្រាប់ Admin ផ្សេងទៀត
                        .requestMatchers("/admin/**").hasRole("ADMIN")

                        // ក្រៅពីនេះត្រូវតែ Authenticated
                        .anyRequest().authenticated()
                )
                .formLogin(Customizer.withDefaults())
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
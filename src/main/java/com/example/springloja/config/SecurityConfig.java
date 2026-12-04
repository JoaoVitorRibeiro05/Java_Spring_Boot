package com.example.springloja.config;

//import com.example.springloja.security.SecurityFilter;
import com.example.springloja.security.SecurityFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private SecurityFilter securityFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // desabilita CSRF
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.GET, "/uploads/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/docs").permitAll()
                        .requestMatchers(HttpMethod.GET, "/v3/api-docs/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/swagger-ui/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/login").permitAll() // Rota de login pública
                        .requestMatchers(HttpMethod.GET, "/usuarios/**").hasRole("ADMIN") // GET em usuários
                        .requestMatchers(HttpMethod.POST, "/usuarios/**").hasRole("ADMIN") // POST em usuários
                        .requestMatchers(HttpMethod.GET, "/produtos/**").permitAll() // público
                        .requestMatchers(HttpMethod.GET, "/categorias/**").permitAll() // público
                        .requestMatchers(HttpMethod.GET, "/clientes/**").permitAll() // público
                        .requestMatchers(HttpMethod.GET, "/vendedores/**").permitAll() // público
                        .requestMatchers(HttpMethod.GET, "/vendas/**").permitAll() // público
                        .requestMatchers(HttpMethod.GET, "/estados/**").permitAll() // público
                        .requestMatchers(HttpMethod.GET, "/regioes/**").permitAll() // público
                        .requestMatchers(HttpMethod.GET, "/cidades/**").permitAll() // público
                        .requestMatchers(HttpMethod.GET, "/editoras/**").permitAll() // público
                        .requestMatchers(HttpMethod.GET, "/autores/**").permitAll() // público
                        .requestMatchers(HttpMethod.GET, "/livros/**").permitAll() //publico
                        .requestMatchers(HttpMethod.GET, "/chefs/**").permitAll() // público
                        .requestMatchers(HttpMethod.GET, "/cozinhas/**").permitAll() // público
                        .requestMatchers(HttpMethod.GET, "/pratos/**").permitAll() //publico
                        .requestMatchers(HttpMethod.GET, "/medicos/**").permitAll() // público
                        .requestMatchers(HttpMethod.GET, "/pacientes/**").permitAll() // público
                        .requestMatchers(HttpMethod.GET, "/consultas/**").permitAll() //publico
                        .requestMatchers(HttpMethod.GET, "/palestrantes/**").permitAll() // público
                        .requestMatchers(HttpMethod.GET, "/espacos/**").permitAll() // público
                        .requestMatchers(HttpMethod.GET, "/eventos/**").permitAll() //publico
                        .anyRequest().authenticated() // restante exige login
                )
                .addFilterBefore(securityFilter, UsernamePasswordAuthenticationFilter.class);
//                .httpBasic(Customizer.withDefaults());
        return http.build();
    }

    // Expõe o AuthenticationManager para uso em Controllers/Services
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    // Encoder padrão para senhas criptografadas em BCrypt
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}


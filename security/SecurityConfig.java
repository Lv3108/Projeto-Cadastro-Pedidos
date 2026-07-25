package exercicio.pedidos.security;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpOutputMessage;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    public SecurityFilterChain filterAdmin(HttpSecurity http) throws Exception {
        System.out.println("<<<<<<<<<Security>>>>>>>>>>>>");
        http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/login").permitAll()
                        .requestMatchers("/swagger-ui/**", "/v3/api-docs/**","/swagger-ui.html").permitAll()
                        .requestMatchers(HttpMethod.POST, "/usuarios").permitAll()
                        .requestMatchers(HttpMethod.POST, "/roles/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/produtos").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/pedidos").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/itemPedidos").authenticated()
                        .requestMatchers(HttpMethod.POST, "/clientes").permitAll()
                        .requestMatchers(HttpMethod.DELETE, "/usuarios").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/roles").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/produtos").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/pedidos").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/itemPedidos").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/clientes").permitAll()
                        .requestMatchers(HttpMethod.PUT, "/usuarios/**").permitAll()
                        .requestMatchers(HttpMethod.PUT, "/roles/**").permitAll()
                        .requestMatchers(HttpMethod.PUT, "/produtos").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/pedidos").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/itemPedidos").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/clientes").permitAll()
                        .anyRequest().authenticated())
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}


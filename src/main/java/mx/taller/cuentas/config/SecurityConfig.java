package mx.taller.cuentas.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.context.annotation.Bean;
import org.springframework.security.web.SecurityFilterChain;
import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
public class SecurityConfig  {
   
    @Bean 
    public SecurityFilterChain configSecurity(HttpSecurity http) throws Exception{
        http
        .csrf(csrf -> csrf.disable()) // desactiva CSRF para permitir POST, PUT y DELETE (201/200/400)
        .authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
        .httpBasic(withDefaults());

        return http.build();
    
    }
}

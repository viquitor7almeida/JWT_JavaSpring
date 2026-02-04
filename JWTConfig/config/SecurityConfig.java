package br.com.projeto.api.config;

import br.com.projeto.api.security.JwtAuthenticationFilter;
import br.com.projeto.api.services.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod; 
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Classe de configuração principal do Spring Security.
 * Define a cadeia de filtros de segurança, as políticas de sessão e os Beans
 * essenciais para a autenticação.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * Define a cadeia de filtros de segurança que será aplicada às requisições.
     * @param http Objeto HttpSecurity para configurar a segurança web.
     * @param jwtAuthFilter O filtro JWT customizado para validação de token.
     * @return A cadeia de filtros configurada.
     * @throws Exception Exceção de configuração do Spring Security.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, JwtAuthenticationFilter jwtAuthFilter) throws Exception {
        return http
                // Desabilita o CSRF (Cross-Site Request Forgery), pois o JWT protege contra isso.
                .csrf(AbstractHttpConfigurer::disable)
                // Define a política de sessão como STATELESS, essencial para JWT (sem sessão HTTP).
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // Configura as regras de autorização para as requisições
                .authorizeHttpRequests(authorize -> authorize
                        // Permite o acesso público ao endpoint de login
                        .requestMatchers(HttpMethod.POST, "/auth/login").permitAll()

                        // Permite a criação de usuários (cadastro)
                        .requestMatchers(HttpMethod.POST, "/users").permitAll()

                        // Permite a listagem de usuários (Ajustar permissão conforme necessidade da aplicação)
                        .requestMatchers(HttpMethod.GET, "/users").permitAll()

                        // Permite a geração de token de teste (MUITO IMPORTANTE: REMOVER OU RESTRINGIR EM PRODUÇÃO)
                        .requestMatchers(HttpMethod.POST, "/auth/test").permitAll()

                        // Bloqueia todas as outras rotas e exige um usuário autenticado
                        .anyRequest().authenticated()
                )
                // Adiciona o nosso filtro JWT antes do filtro padrão de autenticação de username/senha.
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    /**
     * Bean essencial para gerenciar o processo de autenticação (usado pelo AuthService).
     * @param authenticationConfiguration Configuração de autenticação.
     * @return O gerenciador de autenticação.
     * @throws Exception Exceção de configuração.
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    /**
     * Bean para o codificador de senhas, usando BCrypt (padrão de segurança).
     * @return O BCryptPasswordEncoder.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    /**
     * Bean que define qual serviço será usado para carregar os detalhes do usuário 
     * pelo username (email) durante a autenticação.
     * @param userService O serviço que implementa a interface UserDetailsService.
     * @return O serviço de detalhes do usuário.
     */
    @Bean
    public UserDetailsService userDetailsService(UserService userService) {
        return userService;
    }
}

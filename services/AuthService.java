package br.com.projeto.api.services;

import br.com.projeto.api.dto.LoginRequestDTO;
import br.com.projeto.api.dto.LoginResponseDTO;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

/**
 * Serviço responsável por orquestrar o processo de autenticação (login)
 * e geração do token JWT para o usuário.
 */
@Service
public class AuthService {

    // Gerenciador de autenticação do Spring Security (configurado no SecurityConfig)
    private final AuthenticationManager authenticationManager;
    // Serviço para geração e validação do JWT
    private final JwtService jwtService;
    // Serviço para carregar os detalhes do usuário (UserDetails)
    private final UserDetailsService userDetailsService;

    public AuthService(AuthenticationManager authenticationManager, JwtService jwtService, UserDetailsService userDetailsService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    /**
     * Processa a requisição de login.
     * 1. Cria um token de autenticação com as credenciais.
     * 2. Tenta autenticar via AuthenticationManager (que fará a verificação da senha).
     * 3. Se a autenticação for bem-sucedida, gera e retorna o JWT.
     * @param dto DTO contendo email (username) e senha.
     * @return DTO contendo o JWT gerado.
     */
    public LoginResponseDTO login(LoginRequestDTO dto) {
        // Objeto que contém o username (email) e a senha para autenticação
        Authentication authenticationToken = new UsernamePasswordAuthenticationToken(
                dto.getEmail(),
                dto.getPassword()
        );

        // O AuthenticationManager verifica as credenciais. Se falhar, lança uma exceção.
        Authentication authentication = authenticationManager.authenticate(authenticationToken);

        // Se a autenticação for bem-sucedida, o principal é um UserDetails (ou um objeto personalizado)
        String token = jwtService.generateToken((UserDetails) authentication.getPrincipal());
        
        return new LoginResponseDTO(token);
    }
    
    /**
     * Método de teste que gera um token JWT para um usuário existente SEM AUTENTICAÇÃO DE SENHA.
     * ATENÇÃO: DEVE SER USADO APENAS PARA TESTES, desenvolvimento ou endpoints abertos.
     * Nunca use em produção para login de usuários.
     * @param email Email do usuário para o qual o token será gerado.
     * @return DTO contendo o JWT gerado.
     */
    public LoginResponseDTO generateTestToken(String email) {
        // Carrega o usuário (UserDetails)
        UserDetails userDetails = userDetailsService.loadUserByUsername(email); 
        
        // Gera o token (simulando que a autenticação foi bem-sucedida)
        String token = jwtService.generateToken(userDetails);
        
        return new LoginResponseDTO(token);
    }
}

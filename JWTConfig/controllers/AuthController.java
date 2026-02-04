package br.com.projeto.api.controllers;

import br.com.projeto.api.dto.LoginRequestDTO;
import br.com.projeto.api.dto.LoginResponseDTO;
import br.com.projeto.api.services.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller dedicado para autenticação e rotas relacionadas à segurança (login).
 * Mapeado para o prefixo /auth.
 * Lida com o recebimento de credenciais e a entrega do token JWT.
 */
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    /**
     * Endpoint de login principal. Recebe as credenciais (email/senha) e retorna um token JWT.
     * Rota completa: POST /auth/login
     * Requer que o AuthenticationManager valide as credenciais.
     */
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO dto) {
        // O AuthService lida com a autenticação e a geração do token.
        LoginResponseDTO response = authService.login(dto);
        // Retorna 200 OK com o token no corpo da resposta
        return ResponseEntity.ok(response);
    }
    
    /**
     * Endpoint APENAS PARA TESTE/DESENVOLVIMENTO. 
     * Gera um token JWT para o email fornecido SEM verificar a senha no banco de dados.
     * Rota completa: POST /auth/test
     */
    @PostMapping("/test")
    public ResponseEntity<LoginResponseDTO> generateTestToken(@RequestBody LoginRequestDTO dto) {
        // O método de teste usa apenas o email do DTO para gerar o token.
        LoginResponseDTO response = authService.generateTestToken(dto.getEmail());
        // Retorna 200 OK com o token de teste no corpo da resposta
        return ResponseEntity.ok(response);
    }
}

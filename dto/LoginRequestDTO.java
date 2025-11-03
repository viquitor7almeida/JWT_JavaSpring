package br.com.projeto.api.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * Data Transfer Object (DTO) usado para receber as credenciais do usuário
 * na requisição de login (POST /auth/login).
 * * ATENÇÃO: A anotação @Data do Lombok gera getters, setters, 
 * hashCode, equals e toString automaticamente.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequestDTO {
    
    // O campo 'email' é usado como o username para autenticação no Spring Security.
    private String email;
    
    // A 'password' será checada contra o hash armazenado no banco de dados.
    private String password;
}

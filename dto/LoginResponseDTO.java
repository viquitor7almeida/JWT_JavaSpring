package br.com.projeto.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object (DTO) usado para enviar a resposta de login
 * para o cliente. Contém o token JWT gerado.
 * * ATENÇÃO: A anotação @Data do Lombok gera getters, setters, 
 * hashCode, equals e toString automaticamente.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponseDTO {
    
    // O token JWT, que o cliente usará nas próximas requisições 
    // para acessar rotas protegidas.
    private String token;
}

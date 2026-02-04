package br.com.projeto.api.services;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * Serviço responsável pela criação, validação e manipulação de JSON Web Tokens (JWT).
 * Utiliza o JJWT para implementar a lógica de segurança.
 */
@Service
public class JwtService {

    // Injeta a chave secreta (secret) definida no application.properties/yaml.
    @Value("${jwt.secret}")
    private String secretKey;

    // Define a validade padrão do token: 24 horas (em milissegundos).
    private static final long JWT_TOKEN_VALIDITY = 1000 * 60 * 60 * 24;

    /**
     * Gera um token JWT apenas com as claims obrigatórias (subject e datas).
     * @param userDetails Detalhes do usuário (geralmente extraído do banco de dados).
     * @return O token JWT em formato String.
     */
    public String generateToken(UserDetails userDetails) {
        // Chama a sobrecarga com um mapa de claims extras vazio.
        return generateToken(new HashMap<>(), userDetails);
    }

    /**
     * Gera um token JWT com claims extras customizadas.
     * @param extraClaims Claims adicionais para incluir no payload (Ex: roles, ID do usuário).
     * @param userDetails Detalhes do usuário.
     * @return O token JWT em formato String.
     */
    public String generateToken(Map<String, Object> extraClaims, UserDetails userDetails) {
        // Constrói o token usando o builder do JJWT (sintaxe moderna).
        return Jwts.builder()
                .claims(extraClaims) // Adiciona claims extras
                .subject(userDetails.getUsername()) // Define o Subject (o username)
                .issuedAt(new Date(System.currentTimeMillis())) // Data de criação
                .expiration(new Date(System.currentTimeMillis() + JWT_TOKEN_VALIDITY)) // Data de expiração
                .signWith(getSignInKey(), Jwts.SIG.HS256) // Assina com a chave e algoritmo HS256
                .compact(); // Finaliza e compacta o token
    }

    /**
     * Verifica se o token é válido para o usuário fornecido e se não expirou.
     * @param token O token JWT a ser validado.
     * @param userDetails Detalhes do usuário esperado.
     * @return true se o token for válido, false caso contrário.
     */
    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        // Valida se o username no token é o mesmo do UserDetails e se o token não expirou.
        return (username.equals(userDetails.getUsername())) && !isTokenExpired(token);
    }

    // --- Métodos de Extração de Claims ---

    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    private Date extractExpiration(String token) {
        // Extrai a data de expiração do token.
        return extractClaim(token, Claims::getExpiration);
    }

    public String extractUsername(String token) {
        // Extrai o Subject (que é o username neste caso) do token.
        return extractClaim(token, Claims::getSubject);
    }

    /**
     * Método genérico para extrair qualquer claim do token.
     * @param token O token JWT.
     * @param claimsResolver Função que define qual claim deve ser extraída (Ex: Claims::getExpiration).
     * @return O valor da claim.
     */
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        // Cria o parser e verifica a assinatura do token usando a chave secreta.
        Jws<Claims> claimsJws = Jwts.parser()
                .verifyWith(getSignInKey()) // Verifica a assinatura com a chave SecretKey
                .build()
                .parseSignedClaims(token); // Faz o parsing do token assinado

        // Retorna o payload (as claims) do token.
        return claimsJws.getPayload();
    }

    // --- Chave Secreta ---

    /**
     * Converte a chave secreta (String Base64) em uma SecretKey, 
     * que é exigida pelos métodos de assinatura e verificação do JJWT.
     * @return A chave SecretKey para uso no HMAC SHA-256.
     */
    private SecretKey getSignInKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}

package foro.orquidea.api.seguridad;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import foro.orquidea.api.domain.usuario.Usuario;
import lombok.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenService {
    @Value("${jwt.secret}") private String claveSecreta;
    @Value("${jwt.expiration}") private String expiracion;

    public String generarToken(Usuario usuario) {
        Algorithm algoritmo = Algorithm.HMAC256(claveSecreta);
        return JWT.create()
                .withSubject(usuario.getLogin())
                .withExpiresAt(LocalDateTime.now().plusMinutes(Long.parseLong(expiracion)).toInstant(ZoneOffset.of("-06:00")))
                .sign(algoritmo);
    }

    public String getSubject(String tokenJWT) {
        Algorithm algoritmo = Algorithm.HMAC256(claveSecreta);
        return JWT.require(algoritmo).build().verify(tokenJWT).getSubject();
    }
}

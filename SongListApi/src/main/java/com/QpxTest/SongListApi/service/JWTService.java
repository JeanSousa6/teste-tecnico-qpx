//Referencia: https://medium.com/@tericcabrel/implement-jwt-authentication-in-a-spring-boot-3-application-5839e4fd8fac
//Tutorial aula 98: https://www.udemy.com/course/angular-e-spring-boot-full-stack-do-zero-ao-profissional/learn/lecture/57670651#overview

package com.QpxTest.SongListApi.service;

import com.QpxTest.SongListApi.model.Usuario;
import com.QpxTest.SongListApi.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Base64;

@Service
public class JWTService {

    private static final String ALGORITMO = "HmacSHA256";

    @Value("${app.jwt.secret}")
    private String secret;
    @Value("${app.jwt.expiration-second}")
    private long expirationInSeconds;

    public long getExpirationInSeconds() {
        return expirationInSeconds;
    }

    public String gerarToken(Usuario usuario){
        //Fonte: https://www.jwt.io/

        long expiraEm = Instant.now().plusSeconds(expirationInSeconds).getEpochSecond(); //A partir de agora mais 3600s definido antes
        String header = base64EncoderURL("""
                {"alg": "HS256", "typ":"JWT"}
                """);
        String payload = base64EncoderURL("""
                {"sub": "%s" , "nome":"%s", "exp": %d }\s
               \s""".formatted(usuario.getId().toString() , usuario.getLogin() , expiraEm));


        String signature = assinar(header + "." + payload);

        return header + "." + payload + "."+ signature;
    }



    private String base64EncoderURL(String valor){
        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(valor.getBytes(StandardCharsets.UTF_8));
    }

    private String assinar(String conteudo){
        try{
            Mac mac = Mac.getInstance(ALGORITMO);
            byte[] bytesSecret = secret.getBytes(StandardCharsets.UTF_8);
            SecretKeySpec privateKey = new SecretKeySpec(bytesSecret, ALGORITMO);
            mac.init(privateKey);
            mac.doFinal(conteudo.getBytes(StandardCharsets.UTF_8));
            byte[] publicKey = mac.doFinal(conteudo.getBytes(StandardCharsets.UTF_8));

            return  Base64.getUrlEncoder().withoutPadding().encodeToString(publicKey);

        }catch (Exception e){
            throw new IllegalStateException("Erro ao gerar o JWT");
        }
    }
}
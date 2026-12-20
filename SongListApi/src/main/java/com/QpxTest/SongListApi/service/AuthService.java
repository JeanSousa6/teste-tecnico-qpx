package com.QpxTest.SongListApi.service;

import com.QpxTest.SongListApi.dto.AuthDTOResponse;
import com.QpxTest.SongListApi.dto.UsuarioDTOForm;
import com.QpxTest.SongListApi.model.Usuario;
import com.QpxTest.SongListApi.repository.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


import static org.springframework.http.HttpStatus.*;

@Service
public class AuthService {

    //Utilizando um gerador de hash para proteger as senhas do banco
    private final BCryptPasswordEncoder enconder = new BCryptPasswordEncoder(12);


    private UsuarioRepository repository;
    private JWTService jwtService;


    public AuthService(UsuarioRepository usuarioRepository, JWTService jwtService) {
        this.repository = usuarioRepository;
        this.jwtService = jwtService;
    }


    public AuthDTOResponse registrar(UsuarioDTOForm form){

        if(repository.existsByLogin(form.login())){
            throw new ResponseStatusException(CONFLICT, "Usuário já cadastrado.");
        }

        String hashDaSenha = enconder.encode(form.senha());

        Usuario usuario = new Usuario();
        usuario.setLogin(form.login());
        usuario.setSenha(hashDaSenha);

        repository.save(usuario);
        return responseAuth(usuario);
    }

    public AuthDTOResponse autenticar(UsuarioDTOForm form){

        String mensagem = "Login ou senhas inválidos.";

        Usuario usuario = repository.findByLogin(form.login())
                .orElseThrow(() -> new ResponseStatusException(
                        UNAUTHORIZED, mensagem));

        boolean senhaConfere = enconder.matches(form.senha() , usuario.getSenha());
        //Sim confere = true -> vai para return

        //Se Caso NÃO confere = false, dispara exceção!!
        if(!senhaConfere){
            throw new ResponseStatusException(UNAUTHORIZED , mensagem);
        }

        return responseAuth(usuario);
    }

    public AuthDTOResponse responseAuth(Usuario usuario){
        var token = jwtService.gerarToken(usuario);
        var expiraEm = jwtService.getExpirationInSeconds();

        return new AuthDTOResponse(
                token,
                "Bearer",
                expiraEm,
                usuario.getLogin()
        );
    }

}

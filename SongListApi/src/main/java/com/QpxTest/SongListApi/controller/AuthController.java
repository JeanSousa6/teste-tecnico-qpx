package com.QpxTest.SongListApi.controller;


import com.QpxTest.SongListApi.dto.AuthDTOResponse;
import com.QpxTest.SongListApi.dto.UsuarioDTOForm;
import com.QpxTest.SongListApi.model.Usuario;
import com.QpxTest.SongListApi.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AuthController {

    private AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }


    @PostMapping("/signup")
    public AuthDTOResponse cadastrar(@RequestBody @Valid UsuarioDTOForm form){
        return authService.registrar(form);
    }

    @PostMapping("/singin")
    public AuthDTOResponse autenticar(@RequestBody @Valid UsuarioDTOForm form){
        return authService.autenticar(form);
    }

}

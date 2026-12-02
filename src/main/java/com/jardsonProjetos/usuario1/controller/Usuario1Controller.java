package com.jardsonProjetos.usuario1.controller;

import com.jardsonProjetos.usuario1.business.Usuario1Service;
import com.jardsonProjetos.usuario1.business.dto.Usuario1DTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
public class Usuario1Controller {

    private final Usuario1Service usuario1Service;

    @PostMapping
    public ResponseEntity<Usuario1DTO> salvarUsuario(@RequestBody Usuario1DTO dto){
        return ResponseEntity.ok(usuario1Service.salvarUsario(dto));

    }
}

package com.jardsonProjetos.usuario1.controller;

import com.jardsonProjetos.usuario1.business.Usuario1Service;
import com.jardsonProjetos.usuario1.business.dto.Endereco1DTO;
import com.jardsonProjetos.usuario1.business.dto.Telefone1DTO;
import com.jardsonProjetos.usuario1.business.dto.Usuario1DTO;
import com.jardsonProjetos.usuario1.infrastructure.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
public class Usuario1Controller {

    private final Usuario1Service usuario1Service;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    @PostMapping
    public ResponseEntity<Usuario1DTO> salvarUsuario(@RequestBody Usuario1DTO dto){
        return ResponseEntity.ok(usuario1Service.salvarUsario(dto));
    }

    @PostMapping("/login")
    public String login(@RequestBody Usuario1DTO dto){
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getSenha())
        );
        return "Bearer " + jwtUtil.generateToken(authentication.getName());
    }

    @GetMapping
    private ResponseEntity<Usuario1DTO> buscarUsuarioPorEmail(@RequestParam String email){
        return ResponseEntity.ok(usuario1Service.buscarPorUsuarioEmail(email));
    }

    @DeleteMapping("/{email}")
    public ResponseEntity<Void> deletarUsuarioPorEmail(@PathVariable String email){
        usuario1Service.deletarUsuarioPorEmail(email);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Usuario1DTO> atualizaDadoUsuario(@RequestBody Usuario1DTO dto,
                                                           @RequestHeader("Authorization") String token){
        return ResponseEntity.ok(usuario1Service.atualizarDadosUsuario(dto, token));
    }

    @PutMapping("/endereco")
    public ResponseEntity<Endereco1DTO> atualizaEndereco(@RequestBody Endereco1DTO dto,
                                                         @RequestParam("id") Long id){
        return ResponseEntity.ok(usuario1Service.atualizaEndereco(id, dto));
    }

    @PutMapping("/telefone")
    public ResponseEntity<Telefone1DTO> atualizaTelefone(@RequestBody Telefone1DTO dto,
                                                         @RequestParam("id") Long id){
        return ResponseEntity.ok(usuario1Service.atualizaTelefone(id, dto));
    }

    @PostMapping("/endereco")
    public ResponseEntity<Endereco1DTO> cadastroEndereco(@RequestBody Endereco1DTO dto,
                                                         @RequestHeader("Authorization") String token){
        return ResponseEntity.ok(usuario1Service.cadastroEndereco(token, dto));
    }

    @PostMapping("/telefone")
    public ResponseEntity<Telefone1DTO> cadastroTelefone(@RequestBody Telefone1DTO dto,
                                                         @RequestHeader("Authorization") String token){
        return ResponseEntity.ok(usuario1Service.cadastroTelefone(token, dto));
    }


}

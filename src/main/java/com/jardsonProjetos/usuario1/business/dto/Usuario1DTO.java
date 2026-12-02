package com.jardsonProjetos.usuario1.business.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Usuario1DTO {

    private String nome;
    private String email;
    private String senha;
    private List<Endereco1DTO> enderecos;
    private List<Telefone1DTO> telefones;
}

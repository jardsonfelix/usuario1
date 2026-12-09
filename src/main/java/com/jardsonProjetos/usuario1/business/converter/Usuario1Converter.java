package com.jardsonProjetos.usuario1.business.converter;

import com.jardsonProjetos.usuario1.business.dto.Endereco1DTO;
import com.jardsonProjetos.usuario1.business.dto.Telefone1DTO;
import com.jardsonProjetos.usuario1.business.dto.Usuario1DTO;
import com.jardsonProjetos.usuario1.infrastructure.entity.Endereco1;
import com.jardsonProjetos.usuario1.infrastructure.entity.Telefone1;
import com.jardsonProjetos.usuario1.infrastructure.entity.Usuario1;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class Usuario1Converter {

//------------------conversão para Entity--------------------
    public Usuario1 paraUsuario(Usuario1DTO dto){
       return Usuario1.builder()
               .nome(dto.getNome())
               .email(dto.getEmail())
               .senha(dto.getSenha())
               .enderecos(paraListaEnderecos(dto.getEnderecos()))
               .telefones(paraListaTelefone(dto.getTelefones()))
               .build();

    }

    public List<Endereco1> paraListaEnderecos(List<Endereco1DTO> dto){
        return dto.stream().map(this::paraEndereco).toList();
    }

    public Endereco1 paraEndereco(Endereco1DTO dto){
        return Endereco1.builder()
                .rua(dto.getRua())
                .numero(dto.getNumero())
                .cidade(dto.getCidade())
                .complemento(dto.getComplemento())
                .cep(dto.getCep())
                .estado(dto.getEstado())
                .build();
    }

    public List<Telefone1> paraListaTelefone(List<Telefone1DTO> dto){
       return dto.stream().map(this::paraTelefone).toList();
    }

    public Telefone1 paraTelefone(Telefone1DTO dto){
        return Telefone1.builder()
                .numero(dto.getNumero())
                .ddd(dto.getDdd())
                .build();
    }

    //------------------conversão para DTO--------------------
    public Usuario1DTO paraUsuarioDTO(Usuario1 dto){
        return Usuario1DTO.builder()
                .nome(dto.getNome())
                .email(dto.getEmail())
                .senha(dto.getSenha())
                .enderecos(paraListaEnderecosDTO(dto.getEnderecos()))
                .telefones(paraListaTelefoneDTO(dto.getTelefones()))
                .build();

    }

    public List<Endereco1DTO> paraListaEnderecosDTO(List<Endereco1> dto){
        return dto.stream().map(this::paraEnderecoDTO).toList();
    }

    public Endereco1DTO paraEnderecoDTO(Endereco1 dto){
        return Endereco1DTO.builder()
                .rua(dto.getRua())
                .numero(dto.getNumero())
                .cidade(dto.getCidade())
                .complemento(dto.getComplemento())
                .cep(dto.getCep())
                .estado(dto.getEstado())
                .build();
    }

    public List<Telefone1DTO> paraListaTelefoneDTO(List<Telefone1> dto){
        return dto.stream().map(this::paraTelefoneDTO).toList();
    }

    public Telefone1DTO paraTelefoneDTO(Telefone1 dto){
        return Telefone1DTO.builder()
                .numero(dto.getNumero())
                .ddd(dto.getDdd())
                .build();
    }

    public Usuario1 updateUsuario(Usuario1DTO dto, Usuario1 entity) {
        return Usuario1.builder()
                .nome(dto.getNome() != null ? dto.getNome() : entity.getNome())
                .id(entity.getId())
                .senha(dto.getSenha() != null ? dto.getSenha() : entity.getSenha())
                .email(dto.getEmail() != null ? dto.getEmail() : entity.getEmail())
                .enderecos(entity.getEnderecos())
                .telefones(entity.getTelefones())
                .build();
    }
}

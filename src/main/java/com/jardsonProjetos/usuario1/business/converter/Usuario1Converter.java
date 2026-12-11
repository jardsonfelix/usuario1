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

    public Endereco1DTO paraEnderecoDTO(Endereco1 endereco){
        return Endereco1DTO.builder()
                .id(endereco.getId())
                .rua(endereco.getRua())
                .numero(endereco.getNumero())
                .cidade(endereco.getCidade())
                .complemento(endereco.getComplemento())
                .cep(endereco.getCep())
                .estado(endereco.getEstado())
                .build();
    }

    public List<Telefone1DTO> paraListaTelefoneDTO(List<Telefone1> dto){
        return dto.stream().map(this::paraTelefoneDTO).toList();
    }

    public Telefone1DTO paraTelefoneDTO(Telefone1 telefone){
        return Telefone1DTO.builder()
                .id(telefone.getId())
                .ddd(telefone.getDdd())
                .numero(telefone.getNumero())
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

    public Endereco1 updateEndereco(Endereco1DTO dto, Endereco1 entity) {
        return Endereco1.builder()
                .id(entity.getId())
                .rua(dto.getRua() != null ? dto.getRua() : entity.getRua())
                .numero(dto.getNumero() != null ? dto.getNumero() : entity.getNumero())
                .cidade(dto.getCidade() != null ? dto.getCidade() : entity.getCidade())
                .complemento(dto.getComplemento() != null ? dto.getComplemento() : entity.getComplemento())
                .cep(dto.getCep() != null ? dto.getCep() : entity.getCep())
                .estado(dto.getEstado() != null ? dto.getEstado() : entity.getEstado())
                .usuario_id(entity.getUsuario_id())
                .build();
    }

    public Telefone1 updateTelefone(Telefone1DTO dto, Telefone1 entity){
        return Telefone1.builder()
                .id(entity.getId())
                .ddd(dto.getDdd() != null ? dto.getDdd() : entity.getDdd())
                .numero(dto.getNumero() != null ? dto.getNumero() : entity.getNumero())
                .usuario_id(entity.getUsuario_id())
                .build();
    }

    public Endereco1 paraEnderecoEtity(Endereco1DTO dto, Long idUsuario){
        return Endereco1.builder()
                .rua(dto.getRua())
                .cidade(dto.getCidade())
                .cep(dto.getCep())
                .complemento(dto.getComplemento())
                .estado(dto.getEstado())
                .numero(dto.getNumero())
                .usuario_id(idUsuario)
                .build();
    }

    public Telefone1 paraTelefoneEntity(Telefone1DTO dto, Long idUsuario){
        return Telefone1.builder()
                .ddd(dto.getDdd())
                .numero(dto.getNumero())
                .usuario_id(idUsuario)
                .build();

    }
}

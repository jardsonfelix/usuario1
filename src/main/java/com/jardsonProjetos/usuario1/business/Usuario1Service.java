package com.jardsonProjetos.usuario1.business;

import com.jardsonProjetos.usuario1.business.converter.Usuario1Converter;
import com.jardsonProjetos.usuario1.business.dto.Endereco1DTO;
import com.jardsonProjetos.usuario1.business.dto.Telefone1DTO;
import com.jardsonProjetos.usuario1.business.dto.Usuario1DTO;
import com.jardsonProjetos.usuario1.infrastructure.entity.Endereco1;
import com.jardsonProjetos.usuario1.infrastructure.entity.Telefone1;
import com.jardsonProjetos.usuario1.infrastructure.entity.Usuario1;
import com.jardsonProjetos.usuario1.infrastructure.exceptions.ConflictException;
import com.jardsonProjetos.usuario1.infrastructure.exceptions.ResourceNotFoundException;
import com.jardsonProjetos.usuario1.infrastructure.repository.Endereco1Repository;
import com.jardsonProjetos.usuario1.infrastructure.repository.Telefone1Repository;
import com.jardsonProjetos.usuario1.infrastructure.repository.Usuario1Repository;
import com.jardsonProjetos.usuario1.infrastructure.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class Usuario1Service {

    private final Usuario1Repository usuario1Repository;
    private final Usuario1Converter usuario1Converter;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final Endereco1Repository endereco1Repository;
    private final Telefone1Repository telefone1Repository;


    public Usuario1DTO salvarUsario(Usuario1DTO dto) {
        emailExiste(dto.getEmail());
        dto.setSenha(passwordEncoder.encode(dto.getSenha()));
        Usuario1 usuario = usuario1Converter.paraUsuario(dto);
        return usuario1Converter.paraUsuarioDTO(usuario1Repository.save(usuario));
    }

    public void emailExiste(String email) {
        try {
            boolean existe = verificarEmailExistente(email);
            if (existe == true) {
                throw new ConflictException("Email já cadastrado " + email);
            }
        } catch (ConflictException e) {
            throw new ConflictException("Email já cadastrado " + e.getCause());
        }
    }

    public boolean verificarEmailExistente(String email) {
        return usuario1Repository.existsByEmail(email);
    }

    public Usuario1DTO buscarPorUsuarioEmail(String email) {
        try {
            Usuario1 usuario = usuario1Repository.findByEmail(email)
                    .orElseThrow(() -> new ResourceNotFoundException("Esse email não pertence a nenhum usuário cadastrado!"));
            return usuario1Converter.paraUsuarioDTO(usuario);
        } catch (ResourceNotFoundException e) {
            throw new ResourceNotFoundException("Email não pertence a nenhum usuário! " + email);
        }
    }

    public void deletarUsuarioPorEmail(String email){
        usuario1Repository.deleteByEmail(email);
    }

    public Usuario1DTO atualizarDadosUsuario(Usuario1DTO dto, String token){
        String email = jwtUtil.extrairEmailToken(token.substring(7));

        //incriptar senha
        dto.setSenha(dto.getSenha() != null ? passwordEncoder.encode(dto.getSenha()) : null);

        Usuario1 usuario = usuario1Repository.findByEmail(email).orElseThrow(()->
                new ResourceNotFoundException("Email não localizado!"));
        Usuario1 usuarioAtualizado = usuario1Converter.updateUsuario(dto, usuario);
        return usuario1Converter.paraUsuarioDTO(usuario1Repository.save(usuarioAtualizado));
    }

    public Endereco1DTO atualizaEndereco(Long idEndereco, Endereco1DTO endereco1DTO){
        Endereco1 entity = endereco1Repository.findById(idEndereco).orElseThrow(
                ()-> new ResourceNotFoundException("Id não encontrado" + idEndereco));

        Endereco1 endereco = usuario1Converter.updateEndereco(endereco1DTO, entity);
        return usuario1Converter.paraEnderecoDTO(endereco1Repository.save(endereco));
    }

    public Telefone1DTO atualizaTelefone(Long idTelefone, Telefone1DTO telefone1DTO){
        Telefone1 entity = telefone1Repository.findById(idTelefone).orElseThrow(
                ()-> new ResourceNotFoundException("Id não localizado" +  idTelefone));

        Telefone1 telephone = usuario1Converter.updateTelefone(telefone1DTO, entity);
        return usuario1Converter.paraTelefoneDTO(telefone1Repository.save(telephone));
    }

    public Endereco1DTO cadastroEndereco(String token, Endereco1DTO dto){
        String email = jwtUtil.extrairEmailToken(token.substring(7));
        Usuario1 usuario = usuario1Repository.findByEmail(email).orElseThrow(
                ()-> new ResourceNotFoundException("Email não localizado" +  email));

        Endereco1 endereco = usuario1Converter.paraEnderecoEtity(dto, usuario.getId());
        return usuario1Converter.paraEnderecoDTO(endereco1Repository.save(endereco));
    }

    public Telefone1DTO cadastroTelefone(String token, Telefone1DTO dto){
        String email = jwtUtil.extrairEmailToken(token.substring(7));
        Usuario1 usuario = usuario1Repository.findByEmail(email).orElseThrow(
                ()-> new ResourceNotFoundException("Id não localizado" +  email));

        Telefone1 telefone = usuario1Converter.paraTelefoneEntity(dto, usuario.getId());
        return usuario1Converter.paraTelefoneDTO(telefone1Repository.save(telefone));
    }
}

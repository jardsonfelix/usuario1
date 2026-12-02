package com.jardsonProjetos.usuario1.business;

import com.jardsonProjetos.usuario1.business.converter.Usuario1Converter;
import com.jardsonProjetos.usuario1.business.dto.Usuario1DTO;
import com.jardsonProjetos.usuario1.infrastructure.entity.Usuario1;
import com.jardsonProjetos.usuario1.infrastructure.repository.Usuario1Repository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class Usuario1Service {

    private final Usuario1Repository usuario1Repository;
    private final Usuario1Converter usuario1Converter;


    public Usuario1DTO salvarUsario(Usuario1DTO dto){
        Usuario1 usuario = usuario1Converter.paraUsuario(dto);
        return usuario1Converter.paraUsuarioDTO(usuario1Repository.save(usuario));
    }

}

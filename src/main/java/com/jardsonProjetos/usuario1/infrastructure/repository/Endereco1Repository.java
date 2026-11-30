package com.jardsonProjetos.usuario1.infrastructure.repository;


import com.jardsonProjetos.usuario.infrastructure.entity.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Endereco1Repository extends JpaRepository<Endereco, Long> {
}

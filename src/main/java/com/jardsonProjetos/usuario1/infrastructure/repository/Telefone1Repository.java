package com.jardsonProjetos.usuario1.infrastructure.repository;


import com.jardsonProjetos.usuario.infrastructure.entity.Telefone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Telefone1Repository extends JpaRepository<Telefone, Long >{
}

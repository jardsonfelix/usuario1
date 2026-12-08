package com.jardsonProjetos.usuario1.infrastructure.repository;


import com.jardsonProjetos.usuario1.infrastructure.entity.Endereco1;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Endereco1Repository extends JpaRepository<Endereco1, Long> {
}

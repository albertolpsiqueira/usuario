package com.albertolpsiqueira.usuario.infrastructure.repositories;

import com.albertolpsiqueira.usuario.infrastructure.entities.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnderecoRepository extends JpaRepository<Endereco, Long> {
}

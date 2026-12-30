package com.paginasecafe.biblioteca.repository;

import com.paginasecafe.biblioteca.entity.Reader;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReaderRepository extends JpaRepository<Reader, Long> {

    boolean existsByEmail(String email);

    boolean existsByCpf(String cpf);
}

package com.paginasecafe.biblioteca.service;

import com.paginasecafe.biblioteca.entity.Reader;
import com.paginasecafe.biblioteca.exception.BusinessRuleException;
import com.paginasecafe.biblioteca.exception.ResourceNotFoundException;
import com.paginasecafe.biblioteca.repository.ReaderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ReaderService {

    private final ReaderRepository readerRepository;

    public ReaderService(ReaderRepository readerRepository) {
        this.readerRepository = readerRepository;
    }

    @Transactional
    public Reader register(String name, String email, String cpf) {
        if (readerRepository.existsByEmail(email)) {
            throw new BusinessRuleException("Já existe um leitor com este e-mail.");
        }
        if (readerRepository.existsByCpf(cpf)) {
            throw new BusinessRuleException("Já existe um leitor com este CPF.");
        }
        return readerRepository.save(new Reader(name, email, cpf));
    }

    @Transactional(readOnly = true)
    public List<Reader> findAll() {
        return readerRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Reader findById(Long id) {
        return readerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Leitor não encontrado."));
    }
}

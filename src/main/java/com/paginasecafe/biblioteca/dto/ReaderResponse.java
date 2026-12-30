package com.paginasecafe.biblioteca.dto;

import com.paginasecafe.biblioteca.entity.Reader;

public record ReaderResponse(Long id, String name, String email, String cpf) {

    public static ReaderResponse from(Reader reader) {
        return new ReaderResponse(reader.getId(), reader.getName(), reader.getEmail(), reader.getCpf());
    }
}

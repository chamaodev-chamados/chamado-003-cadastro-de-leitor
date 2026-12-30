package com.paginasecafe.biblioteca.service;

import com.paginasecafe.biblioteca.entity.Reader;
import com.paginasecafe.biblioteca.exception.BusinessRuleException;
import com.paginasecafe.biblioteca.exception.ResourceNotFoundException;
import com.paginasecafe.biblioteca.repository.ReaderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReaderServiceTest {

    private static final String EMAIL = "leitora.teste@example.com";
    private static final String CPF = "98765432100";

    @Mock
    private ReaderRepository readerRepository;

    @InjectMocks
    private ReaderService readerService;

    @Test
    void register_shouldSaveNewReader() {
        when(readerRepository.save(any(Reader.class))).thenAnswer(call -> call.getArgument(0));

        Reader reader = readerService.register("Leitora de Teste", EMAIL, CPF);

        assertThat(reader.getEmail()).isEqualTo(EMAIL);
        assertThat(reader.getCpf()).isEqualTo(CPF);
    }

    @Test
    void register_shouldRejectRepeatedEmail() {
        when(readerRepository.existsByEmail(EMAIL)).thenReturn(true);

        assertThatThrownBy(() -> readerService.register("Leitora de Teste", EMAIL, CPF))
                .isInstanceOf(BusinessRuleException.class);
        verify(readerRepository, never()).save(any(Reader.class));
    }

    @Test
    void register_shouldRejectRepeatedCpf() {
        when(readerRepository.existsByCpf(CPF)).thenReturn(true);

        assertThatThrownBy(() -> readerService.register("Leitora de Teste", EMAIL, CPF))
                .isInstanceOf(BusinessRuleException.class);
        verify(readerRepository, never()).save(any(Reader.class));
    }

    @Test
    void findById_shouldFailForUnknownReader() {
        when(readerRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> readerService.findById(99L)).isInstanceOf(ResourceNotFoundException.class);
    }
}

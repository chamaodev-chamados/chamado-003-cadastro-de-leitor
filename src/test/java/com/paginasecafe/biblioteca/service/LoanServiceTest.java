package com.paginasecafe.biblioteca.service;

import com.paginasecafe.biblioteca.entity.Loan;
import com.paginasecafe.biblioteca.entity.Reader;
import com.paginasecafe.biblioteca.exception.BusinessRuleException;
import com.paginasecafe.biblioteca.repository.LoanRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LoanServiceTest {

    private static final LocalDate TODAY = LocalDate.of(2026, 3, 10);

    @Mock
    private LoanRepository loanRepository;

    @Mock
    private ReaderService readerService;

    private LoanService loanService;

    @BeforeEach
    void setUp() {
        Clock clock = Clock.fixed(Instant.parse("2026-03-10T12:00:00Z"), ZoneOffset.UTC);
        loanService = new LoanService(loanRepository, readerService, clock);
    }

    private Reader newReader() {
        return new Reader("Leitor de Teste", "leitor.teste@example.com", "98765432100");
    }

    @Test
    void lend_shouldRegisterTodayAsLoanDate() {
        when(readerService.findById(1L)).thenReturn(newReader());
        when(loanRepository.save(any(Loan.class))).thenAnswer(call -> call.getArgument(0));

        Loan loan = loanService.lend(1L, "Iracema");

        assertThat(loan.getBorrowedOn()).isEqualTo(TODAY);
    }

    @Test
    void lend_shouldRejectReaderAtTheLimit() {
        when(readerService.findById(1L)).thenReturn(newReader());
        when(loanRepository.countByReaderIdAndReturnedOnIsNull(1L)).thenReturn(3L);

        assertThatThrownBy(() -> loanService.lend(1L, "Iracema")).isInstanceOf(BusinessRuleException.class);
        verify(loanRepository, never()).save(any(Loan.class));
    }

    @Test
    void giveBack_shouldRejectReturnedLoan() {
        Loan loan = new Loan(newReader(), "Iracema", TODAY.minusDays(7));
        loan.registerReturn(TODAY.minusDays(1));
        when(loanRepository.findById(1L)).thenReturn(Optional.of(loan));

        assertThatThrownBy(() -> loanService.giveBack(1L)).isInstanceOf(BusinessRuleException.class);
    }
}

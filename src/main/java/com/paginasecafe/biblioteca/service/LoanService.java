package com.paginasecafe.biblioteca.service;

import com.paginasecafe.biblioteca.entity.Loan;
import com.paginasecafe.biblioteca.entity.Reader;
import com.paginasecafe.biblioteca.exception.BusinessRuleException;
import com.paginasecafe.biblioteca.exception.ResourceNotFoundException;
import com.paginasecafe.biblioteca.repository.LoanRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.LocalDate;
import java.util.List;

@Service
public class LoanService {

    static final int MAX_OPEN_LOANS = 3;

    private final LoanRepository loanRepository;
    private final ReaderService readerService;
    private final Clock clock;

    public LoanService(LoanRepository loanRepository, ReaderService readerService, Clock clock) {
        this.loanRepository = loanRepository;
        this.readerService = readerService;
        this.clock = clock;
    }

    @Transactional
    public Loan lend(Long readerId, String bookTitle) {
        Reader reader = readerService.findById(readerId);
        if (loanRepository.countByReaderIdAndReturnedOnIsNull(readerId) >= MAX_OPEN_LOANS) {
            throw new BusinessRuleException("O leitor já está com o máximo de livros emprestados.");
        }
        return loanRepository.save(new Loan(reader, bookTitle, LocalDate.now(clock)));
    }

    @Transactional
    public Loan giveBack(Long loanId) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new ResourceNotFoundException("Empréstimo não encontrado."));
        if (loan.isReturned()) {
            throw new BusinessRuleException("Este livro já foi devolvido.");
        }
        loan.registerReturn(LocalDate.now(clock));
        return loan;
    }

    @Transactional(readOnly = true)
    public List<Loan> findByReader(Long readerId) {
        readerService.findById(readerId);
        return loanRepository.findByReaderIdOrderByBorrowedOnDesc(readerId);
    }
}

package com.paginasecafe.biblioteca.dto;

import com.paginasecafe.biblioteca.entity.Loan;

import java.time.LocalDate;

public record LoanResponse(Long id, Long readerId, String bookTitle, LocalDate borrowedOn, LocalDate returnedOn) {

    public static LoanResponse from(Loan loan) {
        return new LoanResponse(loan.getId(), loan.getReader().getId(), loan.getBookTitle(),
                loan.getBorrowedOn(), loan.getReturnedOn());
    }
}

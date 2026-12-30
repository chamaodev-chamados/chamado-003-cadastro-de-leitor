package com.paginasecafe.biblioteca.repository;

import com.paginasecafe.biblioteca.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoanRepository extends JpaRepository<Loan, Long> {

    List<Loan> findByReaderIdOrderByBorrowedOnDesc(Long readerId);

    long countByReaderIdAndReturnedOnIsNull(Long readerId);
}

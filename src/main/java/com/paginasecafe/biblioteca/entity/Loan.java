package com.paginasecafe.biblioteca.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "loans")
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "reader_id")
    private Reader reader;

    @Column(nullable = false)
    private String bookTitle;

    @Column(nullable = false)
    private LocalDate borrowedOn;

    private LocalDate returnedOn;

    protected Loan() {
    }

    public Loan(Reader reader, String bookTitle, LocalDate borrowedOn) {
        this.reader = reader;
        this.bookTitle = bookTitle;
        this.borrowedOn = borrowedOn;
    }

    public void registerReturn(LocalDate date) {
        this.returnedOn = date;
    }

    public boolean isReturned() {
        return returnedOn != null;
    }

    public Long getId() {
        return id;
    }

    public Reader getReader() {
        return reader;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public LocalDate getBorrowedOn() {
        return borrowedOn;
    }

    public LocalDate getReturnedOn() {
        return returnedOn;
    }
}

package com.paginasecafe.biblioteca.controller;

import com.paginasecafe.biblioteca.dto.CreateLoanRequest;
import com.paginasecafe.biblioteca.dto.LoanResponse;
import com.paginasecafe.biblioteca.service.LoanService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping("/readers/{readerId}/loans")
    public ResponseEntity<LoanResponse> lend(@PathVariable Long readerId, @RequestBody CreateLoanRequest request) {
        LoanResponse response = LoanResponse.from(loanService.lend(readerId, request.bookTitle()));
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/readers/{readerId}/loans")
    public List<LoanResponse> list(@PathVariable Long readerId) {
        return loanService.findByReader(readerId).stream().map(LoanResponse::from).toList();
    }

    @PostMapping("/loans/{id}/return")
    public LoanResponse giveBack(@PathVariable Long id) {
        return LoanResponse.from(loanService.giveBack(id));
    }
}

package com.paginasecafe.biblioteca.controller;

import com.paginasecafe.biblioteca.dto.CreateReaderRequest;
import com.paginasecafe.biblioteca.dto.ReaderResponse;
import com.paginasecafe.biblioteca.service.ReaderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/readers")
public class ReaderController {

    private final ReaderService readerService;

    public ReaderController(ReaderService readerService) {
        this.readerService = readerService;
    }

    @PostMapping
    public ResponseEntity<ReaderResponse> create(@RequestBody CreateReaderRequest request) {
        ReaderResponse response = ReaderResponse.from(
                readerService.register(request.name(), request.email(), request.cpf()));
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public List<ReaderResponse> list() {
        return readerService.findAll().stream().map(ReaderResponse::from).toList();
    }

    @GetMapping("/{id}")
    public ReaderResponse get(@PathVariable Long id) {
        return ReaderResponse.from(readerService.findById(id));
    }
}

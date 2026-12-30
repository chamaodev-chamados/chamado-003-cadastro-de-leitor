INSERT INTO readers (name, email, cpf) VALUES ('Leitora Exemplo Um', 'leitora.um@example.com', '12345678909');
INSERT INTO readers (name, email, cpf) VALUES ('Leitor Exemplo Dois', 'leitor.dois@example.com', '11144477735');

INSERT INTO loans (reader_id, book_title, borrowed_on, returned_on) VALUES (1, 'Dom Casmurro', CURRENT_DATE - 5, NULL);
INSERT INTO loans (reader_id, book_title, borrowed_on, returned_on) VALUES (2, 'Vidas Secas', CURRENT_DATE - 30, CURRENT_DATE - 18);

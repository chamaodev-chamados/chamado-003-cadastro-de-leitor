package com.paginasecafe.biblioteca.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ReaderApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void create_shouldReturnCreatedReader() throws Exception {
        mockMvc.perform(post("/readers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "Leitora de Teste", "email": "leitora.api@example.com", "cpf": "98765432100"}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.cpf").value("98765432100"));
    }

    @Test
    void create_shouldReturnConflictForRepeatedEmail() throws Exception {
        mockMvc.perform(post("/readers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "Outra Leitora", "email": "leitora.um@example.com", "cpf": "98765432100"}
                                """))
                .andExpect(status().isConflict())
                .andExpect(content().json("""
                        {"status": 409, "message": "Já existe um leitor com este e-mail."}
                        """, org.springframework.test.json.JsonCompareMode.STRICT));
    }

    @Test
    void get_shouldReturnStandardErrorForUnknownReader() throws Exception {
        mockMvc.perform(get("/readers/999"))
                .andExpect(status().isNotFound())
                .andExpect(content().json("""
                        {"status": 404, "message": "Leitor não encontrado."}
                        """, org.springframework.test.json.JsonCompareMode.STRICT));
    }
}

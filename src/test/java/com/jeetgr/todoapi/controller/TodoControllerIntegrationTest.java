package com.jeetgr.todoapi.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jeetgr.todoapi.dto.TodoRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
class TodoControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createTodo_withValidRequest_returns201() throws Exception {
        TodoRequest request = new TodoRequest();
        request.setTitle("Buy groceries");

        mockMvc.perform(post("/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Buy groceries"))
                .andExpect(jsonPath("$.completed").value(false));
    }

    @Test
    void createTodo_withBlankTitle_returns400() throws Exception {
        TodoRequest request = new TodoRequest();
        request.setTitle("");

        mockMvc.perform(post("/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title").value("Title must be between 1 to 100 characters"));
    }

    @Test
    void getAllTodos_returnsEmptyList_initially() throws Exception {
        mockMvc.perform(get("/todos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$").isEmpty());
    }

    @Test
    void getTodoById_whenNotExists_returns404() throws Exception {
        mockMvc.perform(get("/todos/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteTodo_whenExists_returns204() throws Exception {
        TodoRequest request = new TodoRequest();
        request.setTitle("To be deleted");

        String response = mockMvc.perform(post("/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andReturn().getResponse().getContentAsString();

        long id = objectMapper.readTree(response).get("id").asLong();

        mockMvc.perform(delete("/todos/" + id))
                .andExpect(status().isNoContent());
    }

    @Test
    void updateTodo_whenExists_returns200() throws Exception {
        TodoRequest createRequest = new TodoRequest();
        createRequest.setTitle("Original title");

        String response = mockMvc.perform(post("/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createRequest)))
                .andReturn().getResponse().getContentAsString();

        long id = objectMapper.readTree(response).get("id").asLong();

        TodoRequest updateRequest = new TodoRequest();
        updateRequest.setTitle("Updated title");
        updateRequest.setCompleted(true);

        mockMvc.perform(put("/todos/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Updated title"))
                .andExpect(jsonPath("$.completed").value(true));
    }
}
package com.jeetgr.todoapi.service;

import com.jeetgr.todoapi.dto.TodoRequest;
import com.jeetgr.todoapi.dto.TodoResponse;
import com.jeetgr.todoapi.mapper.TodoMapper;
import com.jeetgr.todoapi.model.Todo;
import com.jeetgr.todoapi.repository.TodoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TodoServiceTest {

    @Mock
    private TodoRepository todoRepository;

    @Mock
    private TodoMapper todoMapper;

    @InjectMocks
    private TodoService todoService;

    @Test
    void getAllTodos_returnsMappedList() {
        Todo todo = new Todo();
        todo.setId(1L);
        todo.setTitle("Buy groceries");
        todo.setCompleted(false);

        TodoResponse response = new TodoResponse(
                1L,
                "Buy groceries",
                false,
                LocalDateTime.now(),
                LocalDateTime.now()
        );

        when(todoRepository.findAll()).thenReturn(List.of(todo));
        when(todoMapper.toResponse(todo)).thenReturn(response);

        List<TodoResponse> result = todoService.getAllTodos();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getTitle()).isEqualTo("Buy groceries");
        verify(todoRepository, times(1)).findAll();
    }

    @Test
    void createTodo_savesAndReturnsMappedResponse() {
        TodoRequest request = new TodoRequest();
        request.setTitle("Read a book");

        Todo saved = new Todo();
        saved.setId(1L);
        saved.setTitle("Read a book");
        saved.setCompleted(false);

        TodoResponse response = new TodoResponse(
                1L,
                "Read a book",
                false,
                LocalDateTime.now(),
                LocalDateTime.now()
        );

        when(todoRepository.save(any(Todo.class))).thenReturn(saved);
        when(todoMapper.toResponse(saved)).thenReturn(response);

        TodoResponse result = todoService.createTodo(request);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getTitle()).isEqualTo("Read a book");
        verify(todoRepository, times(1)).save(any(Todo.class));
    }

    @Test
    void getTodoById_whenExists_returnsResponse() {
        Todo todo = new Todo();
        todo.setId(1L);
        todo.setTitle("Buy groceries");

        TodoResponse response = new TodoResponse(
                1L,
                "Buy groceries",
                false,
                LocalDateTime.now(),
                LocalDateTime.now()
        );

        when(todoRepository.findById(1L)).thenReturn(Optional.of(todo));
        when(todoMapper.toResponse(todo)).thenReturn(response);

        Optional<TodoResponse> result = todoService.getTodoById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getTitle()).isEqualTo("Buy groceries");
    }

    @Test
    void getTodoById_whenNotExists_returnsEmpty() {
        when(todoRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<TodoResponse> result = todoService.getTodoById(99L);

        assertThat(result).isEmpty();
    }

    @Test
    void deleteTodo_whenExists_returnsTrue() {
        when(todoRepository.existsById(1L)).thenReturn(true);

        boolean result = todoService.deleteTodo(1L);

        assertThat(result).isTrue();
        verify(todoRepository, times(1)).deleteById(1L);
    }

    @Test
    void deleteTodo_whenNotExists_returnsFalse() {
        when(todoRepository.existsById(99L)).thenReturn(false);

        boolean result = todoService.deleteTodo(99L);

        assertThat(result).isFalse();
        verify(todoRepository, never()).deleteById(any());
    }
}
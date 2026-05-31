package com.jeetgr.todoapi.service;

import com.jeetgr.todoapi.dto.TodoRequest;
import com.jeetgr.todoapi.dto.TodoResponse;
import com.jeetgr.todoapi.mapper.TodoMapper;
import com.jeetgr.todoapi.model.Todo;
import com.jeetgr.todoapi.repository.TodoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TodoService {

    private final TodoRepository todoRepository;
    private final TodoMapper todoMapper;

    public TodoService(TodoRepository todoRepository, TodoMapper todoMapper) {
        this.todoRepository = todoRepository;
        this.todoMapper = todoMapper;
    }

    public TodoResponse createTodo(TodoRequest request) {
        Todo todo = new Todo();
        todo.setTitle(request.getTitle());
        todo.setCompleted(false);
        return todoMapper.toResponse(todoRepository.save(todo));
    }

    public Page<TodoResponse> getAllTodos(Pageable pageable) {
        return todoRepository.findAll(pageable)
                .map(todoMapper::toResponse);
    }

    public Optional<TodoResponse> getTodoById(Long id) {
        return todoRepository.findById(id).map(todoMapper::toResponse);
    }

    public Optional<TodoResponse> updateTodo(Long id, TodoRequest request) {
        return todoRepository.findById(id).map(todo -> {
            todo.setTitle(request.getTitle());
            todo.setCompleted(request.isCompleted());
            return todoMapper.toResponse(todoRepository.save(todo));
        });
    }

    public boolean deleteTodo(Long id) {
        if (todoRepository.existsById(id)) {
            todoRepository.deleteById(id);
            return true;
        }

        return false;
    }

}

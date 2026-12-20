package com.todo.list.controller;

import com.todo.list.dto.TodoItemRequestDto;
import com.todo.list.dto.TodoItemResponseDto;
import com.todo.list.dto.TodoItemStatusUpdateDto;
import com.todo.list.service.TodoItemService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/v1/todo")
@Slf4j
public class TodoListController {

    private final TodoItemService todoItemService;

    public TodoListController(TodoItemService todoItemService) {
        this.todoItemService = todoItemService;
    }

    /**
     * Get all the todos
     * no request body
     * returns a list of items
     */
    @GetMapping("")
    public ResponseEntity<List<TodoItemResponseDto>> getAllItems() {
        return new ResponseEntity<>(todoItemService.getAllItems(), HttpStatus.OK);
    }

    /**
     * Create a new
     */
    @PostMapping("/new")
    public ResponseEntity<TodoItemResponseDto> createNewItem(@RequestBody TodoItemRequestDto todoItemRequestDto) {
        return new ResponseEntity<>(todoItemService.createNew(todoItemRequestDto), HttpStatus.CREATED);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TodoItemResponseDto> updateStatusOfItem(@PathVariable UUID id, @RequestBody TodoItemStatusUpdateDto todoItemStatusUpdateDto) {

        return new ResponseEntity<>(
                todoItemService.updateItem(id, todoItemStatusUpdateDto.getStatus()),
                HttpStatus.OK);
    }
}

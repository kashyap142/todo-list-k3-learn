package com.todo.list.service;

import com.todo.list.constants.TodoItemStatus;
import com.todo.list.dto.TodoItemRequestDto;
import com.todo.list.dto.TodoItemResponseDto;
import com.todo.list.exceptions.TodoNotFoundException;
import com.todo.list.models.TodoItemModel;
import com.todo.list.repository.TodoListRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Slf4j
public class TodoItemService {
    private final TodoListRepository todoListRepository;

    public TodoItemService(TodoListRepository todoListRepository) {
        this.todoListRepository = todoListRepository;
    }

    public TodoItemResponseDto createNew(TodoItemRequestDto request) {
        TodoItemModel toSave = new TodoItemModel();
        toSave.setDescription(request.getDescription());
        toSave.setStatus(TodoItemStatus.NEW);

        var saved = todoListRepository.save(toSave);

        log.info("Todo item: {} successfully saved.", saved.getId());

        return mapModelToDto(saved);
    }

    public List<TodoItemResponseDto> getAllItems() {
        log.info("Requesting all todo items");
        return todoListRepository.findAll()
                .stream()
                .map(this::mapModelToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public TodoItemResponseDto updateItem(UUID id, TodoItemStatus status) {
        var existingItem = todoListRepository.findById(id)
                .orElseThrow(() -> new TodoNotFoundException("Todo with id: " + id + " doesn't exists"));

        existingItem.setStatus(status);
        var updated = todoListRepository.save(existingItem);

        log.info("Todo Item {} status updated to {}", updated.getId(), status);
        return mapModelToDto(updated);
    }

    private TodoItemResponseDto mapModelToDto(TodoItemModel model) {
        return TodoItemResponseDto.builder()
                .id(model.getId())
                .description(model.getDescription())
                .status(model.getStatus())
                .createdAt(model.getCreatedAt()).build();
    }

}

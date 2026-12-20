package com.todo.list.dto;

import com.todo.list.constants.TodoItemStatus;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Data
@Builder
public class TodoItemResponseDto {
    private UUID id;
    private String description;
    private TodoItemStatus status;
    private Instant createdAt;
}

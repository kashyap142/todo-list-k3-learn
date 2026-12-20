package com.todo.list.dto;

import com.todo.list.constants.TodoItemStatus;
import lombok.Data;

@Data
public class TodoItemStatusUpdateDto {
    private TodoItemStatus status;
}

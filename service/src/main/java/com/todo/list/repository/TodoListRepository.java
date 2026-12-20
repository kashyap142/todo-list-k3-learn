package com.todo.list.repository;

import com.todo.list.models.TodoItemModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TodoListRepository extends JpaRepository<TodoItemModel, UUID> {

}

package com.buihoangduong.TodoApp.service;

import com.buihoangduong.TodoApp.model.Todo;

import java.util.List;

public interface TodoService {

    public Todo add(Todo newTodo);
    public List<Todo> getAll();
    public void delete(int id);
}

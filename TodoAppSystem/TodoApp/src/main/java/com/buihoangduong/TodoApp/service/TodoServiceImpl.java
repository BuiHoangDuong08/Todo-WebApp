package com.buihoangduong.TodoApp.service;

import com.buihoangduong.TodoApp.model.Todo;
import com.buihoangduong.TodoApp.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoServiceImpl implements TodoService{
    @Autowired
    private TodoRepository todoRepository;

    @Override
    public Todo add(Todo newTodo) {
        if(newTodo.getNote() != null && newTodo.getDate() != null) {
            return todoRepository.save(newTodo);
        }
        throw new IllegalArgumentException("Note và Date không được để trống");
    }

    @Override
    public List<Todo> getAll() {
        return todoRepository.findAll();
    }

    @Override
    public void delete(int id) {
        if(id > 0) {
            todoRepository.deleteById(id);
        }
    }
}

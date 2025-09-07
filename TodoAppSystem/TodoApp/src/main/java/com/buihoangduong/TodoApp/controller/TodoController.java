package com.buihoangduong.TodoApp.controller;

import com.buihoangduong.TodoApp.model.Todo;
import com.buihoangduong.TodoApp.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todo")
@CrossOrigin(origins = "*")
public class TodoController {
    @Autowired
    private TodoService todoService;

    @PostMapping("/add")
    public String add(@RequestBody Todo newTodo){
        todoService.add(newTodo);
        return "Tạo todo thành công";
    }
    @GetMapping("/getAll")
    public List<Todo> getAll(){
        return todoService.getAll();
    }
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id){
        todoService.delete(id);
        return "Xóa todo thành công";
    }
}

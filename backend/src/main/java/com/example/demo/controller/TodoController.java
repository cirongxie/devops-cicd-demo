package com.example.demo.controller;

import com.example.demo.entity.Todo;
import com.example.demo.service.TodoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST 接口层
 * 前端通过这些接口操作待办事项
 */
@RestController
@RequestMapping("/api/todos")
@CrossOrigin(origins = "*")  // 本地开发方便,允许前端跨域访问
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    /** 查询所有 */
    @GetMapping
    public List<Todo> list() {
        return todoService.findAll();
    }

    /** 新增,接收 {"title":"xxx"} */
    @PostMapping
    public Todo create(@RequestBody Map<String, String> body) {
        return todoService.create(body.get("title"));
    }

    /** 切换完成状态 */
    @PutMapping("/{id}/toggle")
    public Todo toggle(@PathVariable Long id) {
        return todoService.toggle(id);
    }

    /** 删除 */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        todoService.delete(id);
    }
}

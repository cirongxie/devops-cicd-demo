package com.example.demo.service;

import com.example.demo.entity.Todo;
import com.example.demo.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 业务逻辑层
 */
@Service
public class TodoService {

    private final TodoRepository todoRepository;

    // 构造器注入(比 @Autowired 字段注入更推荐)
    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    /** 查询全部 */
    public List<Todo> findAll() {
        return todoRepository.findAll();
    }

    /** 新增 */
    public Todo create(String title) {
        return todoRepository.save(new Todo(title));
    }

    /** 修改完成状态 */
    public Todo toggle(Long id) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("待办事项不存在: " + id));
        todo.setDone(!todo.getDone());
        return todoRepository.save(todo);
    }

    /** 删除 */
    public void delete(Long id) {
        todoRepository.deleteById(id);
    }
}

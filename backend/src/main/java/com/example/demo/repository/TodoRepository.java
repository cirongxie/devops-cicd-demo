package com.example.demo.repository;

import com.example.demo.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * 数据访问层,JpaRepository 自带增删改查
 */
@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {
}

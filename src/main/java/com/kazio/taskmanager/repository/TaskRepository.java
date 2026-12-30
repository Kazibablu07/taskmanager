package com.kazio.taskmanager.repository;

import com.kazio.taskmanager.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

// Give Spring Data JPA the Task entity and its ID type.
public interface TaskRepository extends JpaRepository<Task, Long> {
}

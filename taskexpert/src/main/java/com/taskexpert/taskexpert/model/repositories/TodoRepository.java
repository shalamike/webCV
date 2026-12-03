package com.taskexpert.taskexpert.model.repositories;

import com.taskexpert.taskexpert.model.entities.Group;
import com.taskexpert.taskexpert.model.entities.Todo;
import com.taskexpert.taskexpert.model.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TodoRepository extends JpaRepository<Todo, Long> {

    List<Todo> findByAssignedUsersContaining(User user);

    List<Todo> findByGroup(Group group);

    List<Todo> findByCompleted(boolean completed);

    List<Todo> findByCompletedBy(User user);

    List<Todo> findByAssignedUsersContainingAndGroup(
            User user, Group group);
}
package com.taskexpert.taskexpert.model.repositories;

import com.taskexpert.taskexpert.model.entities.User;
import com.taskexpert.taskexpert.model.entities.Group;
import com.taskexpert.taskexpert.model.entities.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    Optional<User> findByEmail(String email);

    List<User> findByGroupsContaining(Group group);

    List<User> findByAssignedTodosContaining(Todo todo);
}
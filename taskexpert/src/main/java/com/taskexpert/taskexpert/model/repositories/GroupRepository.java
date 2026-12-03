package com.taskexpert.taskexpert.model.repositories;

import com.taskexpert.taskexpert.model.entities.Group;
import com.taskexpert.taskexpert.model.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface GroupRepository extends JpaRepository<Group, Long> {

    Optional<Group> findByName(String name);

    List<Group> findByUsersContaining(User user);
}
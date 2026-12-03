package com.taskexpert.taskexpert.model.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

//@Data
@Getter
@Setter
@Entity
@Table(name = "todos", schema = "todos")
public class Todo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(length = 500)
    private String description;

    @ManyToMany
    @JoinTable(
            name = "todo_assignments",
            schema = "todos",
            joinColumns = @JoinColumn(name = "todo_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private Set<User> assignedUsers = new HashSet<>();

    @ManyToOne(optional = false)
    @JoinColumn(name = "group_id", nullable = false)
    private Group group;

    @Column(nullable = false)
    private boolean completed = false;

    @ManyToOne
    @JoinColumn(name = "completed_by")
    private User completedBy;

    private LocalDateTime completedAt;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Todo todo)) return false;
        return isCompleted() == todo.isCompleted() && Objects.equals(getId(), todo.getId()) && Objects.equals(getTitle(), todo.getTitle()) && Objects.equals(getDescription(), todo.getDescription()) && Objects.equals(getAssignedUsers(), todo.getAssignedUsers()) && Objects.equals(getGroup(), todo.getGroup()) && Objects.equals(getCompletedBy(), todo.getCompletedBy()) && Objects.equals(getCompletedAt(), todo.getCompletedAt()) && Objects.equals(getCreatedAt(), todo.getCreatedAt());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getTitle(), getDescription(), getAssignedUsers(), getGroup(), isCompleted(), getCompletedBy(), getCompletedAt(), getCreatedAt());
    }
}
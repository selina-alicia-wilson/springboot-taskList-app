package com.example.taskList.models;

import com.example.taskList.enums.Category;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "tasks")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String title;

    private String description;

    @Enumerated(EnumType.STRING)
    private Category category;

    private boolean isCompleted = false;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonBackReference(value = "user-tasks")
    private User user;

    /**
     *  @JsonBackReference placed on the child class property.
     *  The back-reference property is completely omitted from serialization to break the infinite loop.
     *  here, no user will be called when we serialise a user object, no task will be called when we serialize the user
     * */

}

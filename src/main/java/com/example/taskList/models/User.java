package com.example.taskList.models;

import com.example.taskList.enums.Role;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;


import java.util.List;

@Entity
public class User {
        @Id
        @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
        private Long id;
        @Column(nullable = false, unique = true)
        private String email;

        @Column(nullable = false)
        @JsonIgnore
        private String password;

        @Enumerated(EnumType.STRING)
        @Column(nullable = false)
        private Role role;

        @JsonManagedReference(value = "users-tasks")
        @OneToMany
        @Cascade(CascadeType.ALL)
        private List<Task>  tasksList;
        /**
         * JsonManagedReference marks the forward/parent side of the relationship
         * that should be serialized normally.
         *  @JsonBackReference placed on the child class property. The back-reference property is completely omitted from serialization to break the infinite loop
         * */
}



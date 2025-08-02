package ir.ac.book.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
    @Getter
    @Setter
    @Entity
    @Table(name = "application_user")
    public class User {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int id;
        private String username;
        private String password;
        private Role role;

    }
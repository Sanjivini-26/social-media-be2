package org.example.socialmediabe.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.*;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String username;
    @Column(nullable = false, unique = true)
    private String email;
    @Column(nullable = false)
    private String fullname;


    @Column(nullable = false)
    private String password;

    // Default constructor (required by JPA)
//    public User() {
//    }

    // Parameterized constructor
//    public User(Integer id, String username, String email, String password) {
//        this.id = id;
//        this.username = username;
//        this.email = email;
//        this.password = password;
//    }

    // Optional custom getter
//    public Integer getUserId() {
//        return id;
//    }
}

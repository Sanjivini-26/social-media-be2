package org.example.socialmediabe.repository;

import org.example.socialmediabe.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {
    String findByEmail(String email);
}




package com.example.gtemp.repository;

import com.example.gtemp.model.User;
import org.springframework.data.jpa.repository.JpaRepository; // This will now work
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
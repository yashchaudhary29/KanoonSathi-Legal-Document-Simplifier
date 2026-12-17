package com.example.KanoonSathiBackend.repository;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.KanoonSathiBackend.model.Users;

public interface UsersRepository extends JpaRepository<Users, Long> {
    List<Users> findByEmail(String email);
}

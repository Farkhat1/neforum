package com.example.neforum.pro.repository;

import com.example.neforum.pro.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}

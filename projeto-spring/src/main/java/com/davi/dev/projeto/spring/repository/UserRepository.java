package com.davi.dev.projeto.spring.repository;

import com.davi.dev.projeto.spring.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
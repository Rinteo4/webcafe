package com.example.webcafe.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.webcafe.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {     
}

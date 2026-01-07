package com.example.restdemo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.restdemo.Entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    
}

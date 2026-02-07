package com.unnati.blog.reopositeries;

import org.springframework.data.jpa.repository.JpaRepository;

import com.unnati.blog.entities.User;

public interface UserRepo extends JpaRepository<User, Integer>{

}

package com.example.demo.repository;

import com.example.demo.entity.ApplicationUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AppUserRepo extends JpaRepository<ApplicationUser,Integer> {

 Optional<ApplicationUser> findByUsername(String username);
}

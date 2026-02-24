package com.petadoption.security.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.petadoption.security.entity.UserAccount;

@Repository
public interface UserRepo extends JpaRepository<UserAccount, Integer> {
    Optional<UserAccount> findByUsername(String username);
    List<UserAccount> findByActive(boolean active);
}

package com.finance.backend.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finance.backend.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

}

package com.edtech.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.edtech.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}

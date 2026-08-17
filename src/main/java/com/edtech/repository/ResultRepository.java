package com.edtech.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.edtech.model.Result;

public interface ResultRepository extends JpaRepository<Result, Long> {
}

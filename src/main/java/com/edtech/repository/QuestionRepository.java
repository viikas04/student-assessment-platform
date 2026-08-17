package com.edtech.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.edtech.model.Question;

public interface QuestionRepository extends JpaRepository<Question, Long> {
}

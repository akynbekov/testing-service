package com.itm.space.testingservice.repository;

import com.itm.space.testingservice.model.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepository extends JpaRepository<Question, Integer> {
}

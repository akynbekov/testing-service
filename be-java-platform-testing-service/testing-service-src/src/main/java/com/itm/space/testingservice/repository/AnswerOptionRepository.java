package com.itm.space.testingservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.itm.space.testingservice.model.entity.AnswerOption;

public interface AnswerOptionRepository extends JpaRepository<AnswerOption, Integer> {
}

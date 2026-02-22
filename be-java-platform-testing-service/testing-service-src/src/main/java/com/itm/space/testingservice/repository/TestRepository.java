package com.itm.space.testingservice.repository;

import com.itm.space.testingservice.model.entity.TestEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestRepository extends JpaRepository<TestEntity, Integer> {

}

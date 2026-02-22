package com.itm.space.testingservice.repository;

import com.itm.space.testingservice.BaseIntegrationTest;
import com.itm.space.testingservice.model.entity.TestEntity;
import com.itm.space.testingservice.model.enums.TestStatus;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class TestRepositoryIntegrationTest extends BaseIntegrationTest {

    @Autowired
    private TestRepository testRepository;

    @Autowired
    private EntityManager entityManager;

    @Test
    @DisplayName("Сохраняет сущность и читает по id")
    void shouldSaveAndFindById() {
        TestEntity entity = new TestEntity();
        entity.setTopicId(10);
        entity.setName("Java Basics");
        entity.setDescription("desc");
        entity.setStatus(TestStatus.DRAFT);
        entity.setMaxAttempts(3);
        entity.setCreatedBy(1);

        testRepository.saveAndFlush(entity);

        entityManager.clear();

        var found = testRepository.findById(entity.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo(entity.getName());
        assertThat(found.get().getStatus()).isEqualTo(entity.getStatus());
        assertThat(found.get().getCreatedAt()).isNotNull();
        assertThat(found.get().getUpdatedAt()).isNotNull();
    }

    @Test
    @DisplayName("Обновляет сущность и читает обновлённые данные")
    void shouldUpdateAndReadBack() {
        TestEntity entity = new TestEntity();
        entity.setName("Unique Name 1");
        entity.setDescription("desc");
        entity.setStatus(TestStatus.DRAFT);
        entity.setCreatedBy(1);

        testRepository.saveAndFlush(entity);

        var firstUpdatedAt = entity.getUpdatedAt();

        entity.setDescription("updated");
        testRepository.saveAndFlush(entity);

        entityManager.clear();

        TestEntity reloaded = testRepository.findById(entity.getId()).orElseThrow();
        assertThat(reloaded.getDescription()).isEqualTo("updated");
        assertThat(reloaded.getUpdatedAt()).isAfterOrEqualTo(firstUpdatedAt);
    }
}

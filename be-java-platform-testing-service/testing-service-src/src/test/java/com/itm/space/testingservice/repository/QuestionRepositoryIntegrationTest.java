package com.itm.space.testingservice.repository;

import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import jakarta.persistence.EntityManager;
import com.itm.space.testingservice.BaseIntegrationTest;
import com.itm.space.testingservice.model.entity.Question;
import com.itm.space.testingservice.model.enums.TestStatus;
import com.itm.space.testingservice.model.entity.TestEntity;
import com.itm.space.testingservice.model.enums.QuestionType;
import org.springframework.beans.factory.annotation.Autowired;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class QuestionRepositoryIntegrationTest extends BaseIntegrationTest {

    @Autowired
    private EntityManager entityManager;
    @Autowired
    private QuestionRepository questionRepository;
    @Autowired
    private TestRepository testRepository;
    private TestEntity test;
    private Question question;

    @BeforeEach
    void setUp() {
        test = new TestEntity();
        test.setName("ProJava");
        test.setDescription("Java test");
        test.setStatus(TestStatus.PUBLISHED);
        test.setCreatedBy(1);
        testRepository.saveAndFlush(test);

        question = new Question();
        question.setTest(test);
        question.setText("Где найти документацию?");
        question.setType(QuestionType.SINGLE);
        question.setPosition(1);
        questionRepository.saveAndFlush(question);

        entityManager.clear();
    }

    @Test
    @DisplayName("Создание и получение Question по id")
    void testCreateAndFindById() {
        Optional<Question> found = questionRepository.findById(question.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getText()).isEqualTo("Где найти документацию?");
        assertThat(found.get().getType()).isEqualTo(QuestionType.SINGLE);
        assertThat(found.get().getPosition()).isEqualTo(1);
        assertThat(found.get().getTest().getId()).isEqualTo(test.getId());
    }

    @Test
    @DisplayName("Обновление Question и проверка изменений")
    void testUpdateQuestion() {
        question.setText("Где читать Javadoc?");
        question.setPosition(2);
        question.setType(QuestionType.MULTIPLE);

        questionRepository.saveAndFlush(question);
        entityManager.clear();

        Optional<Question> updated = questionRepository.findById(question.getId());
        assertThat(updated).isPresent();
        assertThat(updated.get().getText()).isEqualTo("Где читать Javadoc?");
        assertThat(updated.get().getPosition()).isEqualTo(2);
        assertThat(updated.get().getType()).isEqualTo(QuestionType.MULTIPLE);
    }
}
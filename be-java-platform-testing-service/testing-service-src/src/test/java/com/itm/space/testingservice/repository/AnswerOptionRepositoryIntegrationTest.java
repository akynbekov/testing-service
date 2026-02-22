package com.itm.space.testingservice.repository;

import com.itm.space.testingservice.BaseIntegrationTest;
import com.itm.space.testingservice.model.entity.AnswerOption;
import com.itm.space.testingservice.model.entity.Question;
import com.itm.space.testingservice.model.entity.TestEntity;
import com.itm.space.testingservice.model.enums.QuestionType;
import com.itm.space.testingservice.model.enums.TestStatus;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class AnswerOptionRepositoryIntegrationTest extends BaseIntegrationTest {

    @Autowired
    private EntityManager entityManager;
    @Autowired
    private QuestionRepository questionRepository;
    @Autowired
    private TestRepository testRepository;
    @Autowired
    private AnswerOptionRepository answerOptionRepository;

    private TestEntity test;
    private Question question;
    private AnswerOption answerOption;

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

        answerOption = AnswerOption.builder()
                .question(question)
                .answer("На официальном сайте Oracle")
                .isCorrect(true)
                .orderNum(1)
                .build();
        answerOptionRepository.saveAndFlush(answerOption);

        entityManager.clear();
    }

    @Test
    @DisplayName("Значение isCorrect по умолчанию = false")
    void testIsCorrectDefaultValue() {
        AnswerOption optionWithoutIsCorrect = AnswerOption.builder()
                .question(question)
                .answer("StackOverflow")
                .orderNum(2)
                .build();

        answerOptionRepository.saveAndFlush(optionWithoutIsCorrect);
        entityManager.clear();

        AnswerOption saved = answerOptionRepository
                .findById(optionWithoutIsCorrect.getId())
                .orElseThrow();

        assertThat(saved.getIsCorrect()).isFalse();
    }

    @Test
    @DisplayName("Получение AnswerOption по id")
    void testCreateAndFindById() {
        Optional<AnswerOption> found = answerOptionRepository.findById(answerOption.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getAnswer()).isEqualTo("На официальном сайте Oracle");
        assertThat(found.get().getIsCorrect()).isTrue();
        assertThat(found.get().getOrderNum()).isEqualTo(1);
        assertThat(found.get().getQuestion().getId()).isEqualTo(question.getId());
    }

    @Test
    @DisplayName("Обновление AnswerOption и проверка изменений")
    void testUpdateAnswerOption() {
        answerOption.setAnswer("google");
        answerOption.setIsCorrect(false);
        answerOption.setOrderNum(2);

        answerOptionRepository.saveAndFlush(answerOption);
        entityManager.clear();

        Optional<AnswerOption> updated = answerOptionRepository.findById(answerOption.getId());
        assertThat(updated).isPresent();
        assertThat(updated.get().getAnswer()).isEqualTo("google");
        assertThat(updated.get().getIsCorrect()).isFalse();
        assertThat(updated.get().getOrderNum()).isEqualTo(2);
    }
}

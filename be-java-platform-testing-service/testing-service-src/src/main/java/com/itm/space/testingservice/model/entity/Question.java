package com.itm.space.testingservice.model.entity;

import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.Id;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import org.hibernate.type.SqlTypes;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.FetchType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import org.hibernate.annotations.Comment;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.JdbcTypeCode;
import com.itm.space.testingservice.model.enums.QuestionType;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "questions")
public class Question {
    @Id
    @Comment("Уникальный идентификатор вопросов")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @Comment("Идентификатор теста")
    @JoinColumn(name = "test_id", nullable = false)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private TestEntity test;

    @NotNull
    @Comment("Текст вопроса")
    @Column(name = "text", nullable = false)
    private String text;

    @NotNull
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "type", nullable = false, columnDefinition = "question_type_enum")
    @Comment("Тип вопроса ('SINGLE','MULTIPLE','TEXT'), определяет механику ответа и логику проверки")
    private QuestionType type;

    @NotNull
    @Column(name = "position", nullable = false)
    @Comment("Порядковый номер вопроса в тесте")
    private Integer position;
}

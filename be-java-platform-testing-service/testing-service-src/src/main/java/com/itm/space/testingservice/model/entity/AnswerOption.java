package com.itm.space.testingservice.model.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.Builder;
import jakarta.persistence.Id;
import lombok.NoArgsConstructor;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import org.hibernate.annotations.Comment;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "answer_options")
public class AnswerOption {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Comment("Уникальный идентификатор варианта ответа")
    private Integer id;

    @OnDelete(action = OnDeleteAction.CASCADE)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "question_id", nullable = false)
    @Comment("Идентификатор вопроса")
    private Question question;

    @Column(name = "answer", nullable = false)
    @Comment("Текст варианта ответа, используется для вопросов типов single choice и multiple choice")
    private String answer;

    @Column(name = "is_correct", nullable = false)
    @Comment("Признак правильности варианта для автопроверки")
    @Builder.Default
    private Boolean isCorrect = false;

    @Column(name = "order_num", nullable = false)
    @Comment("Порядок отображения варианта внутри вопроса")
    private Integer orderNum;
}


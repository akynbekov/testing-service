-- Уникальность порядковых номеров.
-- В одном тесте номер вопроса (position) не должен повторяться:
--   (test_id, position) — уникальная пара.
ALTER TABLE questions
    ADD CONSTRAINT uq_questions_test_position
        UNIQUE (test_id, position);

-- В одном вопросе номер варианта ответа (order_num) не должен повторяться:
--   (question_id, order_num) — уникальная пара.
ALTER TABLE answer_options
    ADD CONSTRAINT uq_answer_options_question_order
        UNIQUE (question_id, order_num);

-- Индексы.
-- Ускоряет выборки вопросов по тесту и каскадные удаления теста
CREATE INDEX IF NOT EXISTS idx_questions_test_id
    ON questions (test_id);

-- Ускоряет выборки вариантов по вопросу и каскадные удаления вопроса
CREATE INDEX IF NOT EXISTS idx_answer_options_question_id
    ON answer_options (question_id);
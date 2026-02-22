CREATE TABLE IF NOT EXISTS answer_options
(
    id          SERIAL  PRIMARY KEY,
    question_id INT     NOT NULL,
    answer      TEXT    NOT NULL,
    is_correct  BOOLEAN NOT NULL DEFAULT FALSE,
    order_num   INT     NOT NULL,

    CONSTRAINT fk_answer_options_question
        FOREIGN KEY (question_id)
            REFERENCES questions (id)
                ON DELETE CASCADE
);
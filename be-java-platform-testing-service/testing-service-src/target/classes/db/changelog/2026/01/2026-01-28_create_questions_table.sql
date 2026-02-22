CREATE TYPE question_type_enum
    AS ENUM ('SINGLE', 'MULTIPLE', 'TEXT');

CREATE TABLE IF NOT EXISTS questions
(
    id       SERIAL PRIMARY KEY,
    test_id  INT                NOT NULL,
    text     TEXT               NOT NULL,
    type     question_type_enum NOT NULL,
    position INT                NOT NULL,

    CONSTRAINT fk_questions_test
        FOREIGN KEY (test_id)
            REFERENCES tests (id)
            ON DELETE CASCADE
);
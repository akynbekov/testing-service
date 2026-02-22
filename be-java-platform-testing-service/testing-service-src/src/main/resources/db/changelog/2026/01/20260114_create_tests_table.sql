DO $$
    BEGIN
        BEGIN
            CREATE TYPE test_status AS ENUM ('DRAFT', 'PUBLISHED', 'ARCHIVED', 'IN_PROGRESS');
        EXCEPTION WHEN duplicate_object THEN
            NULL;
        END;
    END$$;

CREATE TABLE IF NOT EXISTS tests (
    id SERIAL PRIMARY KEY,
    topic_id INTEGER NULL,
    name VARCHAR(255) NOT NULL,
    description TEXT NOT NULL,
    status test_status NOT NULL,
    max_attempts INTEGER NULL,
    created_by INTEGER NOT NULL,
    created_at TIMESTAMPTZ NOT NULL,
    updated_at TIMESTAMPTZ NOT NULL
                                 );
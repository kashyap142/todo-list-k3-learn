CREATE SCHEMA IF NOT EXISTS homelab;

CREATE TABLE IF NOT EXISTS homelab.todo_item (
    id              UUID        PRIMARY KEY DEFAULT gen_random_uuid(),
    description     TEXT        NOT NULL,
    status          VARCHAR(20) NOT NULL CHECK (status IN ('NEW', 'COMPLETE')),
    created_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at      TIMESTAMPTZ NOT NULL DEFAULT now()
);

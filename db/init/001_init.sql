-- =========================
-- TaskManager DB (PostgreSQL)
-- Recommended baseline
-- =========================

-- 1) Enums
DO $$
BEGIN
    IF NOT EXISTS (SELECT 1 FROM pg_type WHERE typname = 'task_status') THEN
        CREATE TYPE task_status AS ENUM ('NEW', 'IN_PROGRESS', 'DONE');
    END IF;

    IF NOT EXISTS (SELECT 1 FROM pg_type WHERE typname = 'task_type') THEN
        CREATE TYPE task_type AS ENUM ('TASK', 'EPIC', 'SUBTASK');
    END IF;
END$$;

-- 2) Common trigger for updated_at
CREATE OR REPLACE FUNCTION set_updated_at()
RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = now();
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

-- 3) Tasks
CREATE TABLE IF NOT EXISTS tasks (
    id                BIGSERIAL PRIMARY KEY,
    title             VARCHAR(255) NOT NULL CHECK (btrim(title) <> ''),
    description       TEXT,
    status            task_status NOT NULL DEFAULT 'NEW',
    start_time        TIMESTAMPTZ,
    duration_minutes  BIGINT CHECK (duration_minutes IS NULL OR duration_minutes >= 0),
    created_at        TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at        TIMESTAMPTZ NOT NULL DEFAULT now()
);

DROP TRIGGER IF EXISTS trg_tasks_updated_at ON tasks;
CREATE TRIGGER trg_tasks_updated_at
BEFORE UPDATE ON tasks
FOR EACH ROW EXECUTE FUNCTION set_updated_at();

-- 4) Epics
CREATE TABLE IF NOT EXISTS epics (
    id                BIGSERIAL PRIMARY KEY,
    title             VARCHAR(255) NOT NULL CHECK (btrim(title) <> ''),
    description       TEXT,
    status            task_status NOT NULL DEFAULT 'NEW',
    start_time        TIMESTAMPTZ,
    duration_minutes  BIGINT CHECK (duration_minutes IS NULL OR duration_minutes >= 0),
    created_at        TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at        TIMESTAMPTZ NOT NULL DEFAULT now()
);

DROP TRIGGER IF EXISTS trg_epics_updated_at ON epics;
CREATE TRIGGER trg_epics_updated_at
BEFORE UPDATE ON epics
FOR EACH ROW EXECUTE FUNCTION set_updated_at();

-- 5) Subtasks
CREATE TABLE IF NOT EXISTS   (
    id                BIGSERIAL PRIMARY KEY,
    epic_id           BIGINT NOT NULL REFERENCES epics(id) ON DELETE CASCADE,
    title             VARCHAR(255) NOT NULL CHECK (btrim(title) <> ''),
    description       TEXT,
    status            task_status NOT NULL DEFAULT 'NEW',
    start_time        TIMESTAMPTZ,
    duration_minutes  BIGINT CHECK (duration_minutes IS NULL OR duration_minutes >= 0),
    created_at        TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at        TIMESTAMPTZ NOT NULL DEFAULT now()
);

DROP TRIGGER IF EXISTS trg_subtasks_updated_at ON subtasks;
CREATE TRIGGER trg_subtasks_updated_at
BEFORE UPDATE ON subtasks
FOR EACH ROW EXECUTE FUNCTION set_updated_at();

-- 6) View history
CREATE TABLE IF NOT EXISTS task_history (
    id         BIGSERIAL PRIMARY KEY,
    task_type  task_type NOT NULL,
    task_id    BIGINT NOT NULL,
    viewed_at  TIMESTAMPTZ NOT NULL DEFAULT now()
);

-- 7) Indexes
CREATE INDEX IF NOT EXISTS idx_subtasks_epic_id            ON subtasks(epic_id);
CREATE INDEX IF NOT EXISTS idx_tasks_start_time            ON tasks(start_time);
CREATE INDEX IF NOT EXISTS idx_epics_start_time            ON epics(start_time);
CREATE INDEX IF NOT EXISTS idx_subtasks_start_time         ON subtasks(start_time);
CREATE INDEX IF NOT EXISTS idx_task_history_viewed_at      ON task_history(viewed_at);
CREATE INDEX IF NOT EXISTS idx_task_history_type_id_viewed ON task_history(task_type, task_id, viewed_at DESC);

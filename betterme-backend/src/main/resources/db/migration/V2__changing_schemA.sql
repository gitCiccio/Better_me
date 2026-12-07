ALTER TABLE daily_task
    ALTER COLUMN id DROP IDENTITY;

ALTER TABLE daily_task
    ALTER COLUMN id TYPE uuid USING gen_random_uuid(),
    ALTER COLUMN id SET DEFAULT gen_random_uuid(),
    ADD CONSTRAINT daily_task_id_user_key UNIQUE (id, user_id);

ALTER TABLE daily_checkin
    ADD COLUMN id uuid NOT NULL DEFAULT gen_random_uuid(),
    DROP CONSTRAINT daily_checkin_pkey,
    ADD CONSTRAINT daily_checkin_pkey PRIMARY KEY (id),
    ADD CONSTRAINT daily_checkin_user_date_key UNIQUE (user_id, checkin_date);

CREATE TABLE task_label (
    id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id varchar(255) NOT NULL,
    name varchar(80) NOT NULL CHECK (btrim(name) <> ''),
    label_type varchar(40) NOT NULL CHECK (btrim(label_type) <> ''),
    color varchar(7) NOT NULL CHECK (color ~ '^#[0-9A-Fa-f]{6}$'),
    UNIQUE (id, user_id)
);

CREATE UNIQUE INDEX task_label_user_type_name_key
    ON task_label (user_id, lower(btrim(label_type)), lower(btrim(name)));

CREATE TABLE daily_task_label (
    task_id uuid NOT NULL,
    label_id uuid NOT NULL,
    user_id varchar(255) NOT NULL,
    PRIMARY KEY (task_id, label_id),
    FOREIGN KEY (task_id, user_id)
        REFERENCES daily_task (id, user_id) ON DELETE CASCADE,
    FOREIGN KEY (label_id, user_id)
        REFERENCES task_label (id, user_id) ON DELETE CASCADE
);

CREATE INDEX daily_task_label_label_id_idx ON daily_task_label (label_id);
CREATE USER keycloak_user WITH PASSWORD 'keycloak_user_password';
CREATE DATABASE keycloak_db OWNER keycloak_user;

CREATE TABLE tasks (
    id              UUID            NOT NULL,
    title           VARCHAR(200)    NOT NULL,
    description     VARCHAR(4000),
    priority        VARCHAR(20)     NOT NULL,
    deadline        TIMESTAMPTZ     NOT NULL,
    status          VARCHAR(20)     NOT NULL,
    assignee        VARCHAR         NOT NULL,
    created_by      VARCHAR         NOT NULL,
    created_at      TIMESTAMPTZ     NOT NULL,
    updated_at      TIMESTAMPTZ     NOT NULL,

    CONSTRAINT pk_products PRIMARY KEY (id)
);


INSERT INTO tasks (title, description, priority, deadline, status, assignee, created_by, created_at, updated_at)
VALUES ('title','description','LOW','2026-12-12T13:50:32.596470Z','TODO','Jonn Wick','John Doe','2026-12-03T13:50:32.596470Z','2026-12-03T13:50:32.596470Z');

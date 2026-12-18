CREATE TABLE book (
    id         SERIAL PRIMARY KEY,
    title      VARCHAR(200) NOT NULL,
    author     VARCHAR(150) NOT NULL,
    isbn       VARCHAR(20)  NOT NULL UNIQUE,
    stock      INTEGER      NOT NULL DEFAULT 0
);
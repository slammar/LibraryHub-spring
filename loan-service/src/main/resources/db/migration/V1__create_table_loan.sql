CREATE TABLE loan (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    user_id     INT         NOT NULL,
    book_id     INT         NOT NULL,
    loan_date   DATE        NOT NULL,
    due_date    DATE        NOT NULL,
    return_date DATE        NULL,
    status      VARCHAR(20) NOT NULL
);
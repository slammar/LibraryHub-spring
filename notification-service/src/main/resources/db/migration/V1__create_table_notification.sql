CREATE TABLE notification (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    user_id    INT          NOT NULL,
    loan_id    INT          NOT NULL,
    message    VARCHAR(255) NOT NULL,
    created_at DATETIME     NOT NULL
);
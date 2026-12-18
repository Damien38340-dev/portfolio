CREATE TABLE message (
    id BIGINT NOT NULL AUTO_INCREMENT,
    sender VARCHAR(255),
    recipient VARCHAR(255),
    content TEXT,
    send_at DATETIME,
    PRIMARY KEY (id)
);


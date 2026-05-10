CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50),
    password VARCHAR(25)
);

INSERT INTO users(username, password) VALUES ('Andrew', '1234');
INSERT INTO users(username, password) VALUES ('Ana', 'pass');

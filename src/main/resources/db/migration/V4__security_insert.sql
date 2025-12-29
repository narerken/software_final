INSERT INTO roles (name) VALUES ('ADMIN');
INSERT INTO roles (name) VALUES ('USER');
INSERT INTO roles (name) VALUES ('SELLER');

INSERT INTO users (email, password, blocked) VALUES (
                                                        'admin@example.com',
                                                        '$2a$12$0wWIsq7NEEnhYHVQ8yh9r.mQ5LnqaQCh/KsoGqZFCdSgm25jBwLae',
                                                        FALSE
                                                    );

INSERT INTO user_roles (user_id, role_id)
SELECT u.id, r.id
FROM users u, roles r
WHERE u.email = 'admin@example.com' AND r.name = 'ADMIN';
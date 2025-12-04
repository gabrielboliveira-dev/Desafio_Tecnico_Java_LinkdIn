INSERT INTO users (name) VALUES ('Alice'), ('Bob'), ('Charlie'), ('David');
INSERT INTO connections (user_id, friend_id) VALUES (1, 2), (2, 1);
INSERT INTO connections (user_id, friend_id) VALUES (2, 3), (3, 2);
INSERT INTO connections (user_id, friend_id) VALUES (2, 4), (4, 2);
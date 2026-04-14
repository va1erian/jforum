INSERT INTO FORUM_USER (id, email, lastLogDate, nickname, passHash, regDate, type) VALUES (1, 'admin@admin.com', CURRENT_TIMESTAMP, 'admin', 'pass', CURRENT_TIMESTAMP, 'ADMINISTRATOR');
INSERT INTO Board (id, name, description) VALUES (1, 'General Discussion', 'Talk about anything');
INSERT INTO Board (id, name, description) VALUES (2, 'Empty Board', 'This board has no topics');
INSERT INTO Topic (id, board_id, title, content, author_id, postDate) VALUES (1, 1, 'Welcome', 'Welcome to the forum', 1, CURRENT_TIMESTAMP);

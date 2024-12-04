CREATE DATABASE kalimaeditor;
USE kalimaeditor;

CREATE TABLE files (
	id INT(11) NOT NULL AUTO_INCREMENT,
	name VARCHAR(255) NOT NULL COLLATE 'utf8mb4_general_ci',
	hash VARCHAR(255) NOT NULL COLLATE 'utf8mb4_general_ci',
	created_date TIMESTAMP NOT NULL DEFAULT current_timestamp(),
	modified_date TIMESTAMP NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp(),
	PRIMARY KEY (id) USING BTREE
)
COLLATE='utf8mb4_general_ci'
ENGINE=InnoDB
AUTO_INCREMENT=7
;

CREATE TABLE pages (
	id INT(11) NOT NULL AUTO_INCREMENT,
	file_id INT(11) NOT NULL,
	page_number INT(11) NOT NULL,
	content LONGTEXT NOT NULL COLLATE 'utf8mb4_general_ci',
	PRIMARY KEY (id) USING BTREE,
	UNIQUE INDEX file_id (file_id, page_number) USING BTREE,
	CONSTRAINT pages_ibfk_1 FOREIGN KEY (file_id) REFERENCES files (id) ON UPDATE RESTRICT ON DELETE CASCADE
)
COLLATE='utf8mb4_general_ci'
ENGINE=InnoDB
;

CREATE TABLE transliterated_pages (
	id INT(11) NOT NULL AUTO_INCREMENT,
	page_id INT(11) NOT NULL,
	content LONGTEXT NOT NULL COLLATE 'utf8mb4_general_ci',
	PRIMARY KEY (id) USING BTREE,
	UNIQUE INDEX page_id (page_id) USING BTREE,
	CONSTRAINT transliterated_pages_ibfk_1 FOREIGN KEY (page_id) REFERENCES pages (id) ON UPDATE RESTRICT ON DELETE CASCADE
)
COLLATE='utf8mb4_general_ci'
ENGINE=InnoDB
;
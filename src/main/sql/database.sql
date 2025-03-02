DROP DATABASE IF EXISTS julka;
CREATE DATABASE IF NOT EXISTS julka;
USE julka;

CREATE TABLE IF NOT EXISTS users(
	user_id BIGINT  NOT NULL PRIMARY KEY AUTO_INCREMENT,
	login VARCHAR(255) NOT NULL,
	password VARCHAR(255) NOT NULL,
	name VARCHAR(255) NOT NULL,
	surname VARCHAR(255) NOT NULL,
	acc_type ENUM('T', 'A') NOT NULL,

	UNIQUE(login)
);

INSERT INTO users(login, password, name, surname, acc_type) VALUES
	('login1', 'pass', 'Jan', 'Kowalski', 'T'),
	('login2', 'pass', 'Anna', 'Nowak', 'A');

CREATE TABLE IF NOT EXISTS products(
	product_id BIGINT NOT NULL PRIMARY KEY AUTO_INCREMENT,
	name VARCHAR(255) NOT NULL,

	UNIQUE(name)
);

INSERT INTO products(name) VALUES
	('chleb'),
	('bułka'),
	('pączek'),
	('pizzerka');

CREATE TABLE IF NOT EXISTS reports(
	report_id BIGINT NOT NULL PRIMARY KEY AUTO_INCREMENT,
	date TIMESTAMP NOT NULL,
	production_shift ENUM('1', '2', '3') NOT NULL,
	product_id BIGINT NOT NULL, 
	appearance VARCHAR(255) NOT NULL,
	structure VARCHAR(255) NOT NULL,
	taste VARCHAR(255) NOT NULL,
	smell VARCHAR(255) NOT NULL,
	packaging BOOLEAN NOT NULL,
	package_validation VARCHAR(255),
	accepted BOOLEAN NOT NULL,
	user_id BIGINT NOT NULL,
	user_shift ENUM('1', '2', '3') NOT NULL,

	UNIQUE(product_id, date, production_shift, packaging),
	
	FOREIGN KEY reports_fk_product(product_id) REFERENCES products(product_id),
	FOREIGN KEY reports_fk_user(user_id) REFERENCES users(user_id)
);

CREATE TABLE IF NOT EXISTS report_masses(
	measurement_id BIGINT NOT NULL PRIMARY KEY AUTO_INCREMENT,
	report_id BIGINT NOT NULL,
	value_number INT NOT NULL,
	value INT NOT NULL,

	FOREIGN KEY report_masses_fk_report(report_id) REFERENCES reports(report_id)
);

CREATE TABLE IF NOT EXISTS appearance(
	name VARCHAR(255) NOT NULL PRIMARY KEY
);

INSERT INTO appearance(name) VALUES
	('ładny'),
	('brzydki'),
	('inny');

CREATE TABLE IF NOT EXISTS structure(
	name VARCHAR(255) NOT NULL PRIMARY KEY
);

INSERT INTO structure(name) VALUES
	('miękki'),
	('twardy'),
	('inna');

CREATE TABLE IF NOT EXISTS taste(
	name VARCHAR(255) NOT NULL PRIMARY KEY
);

INSERT INTO taste(name) VALUES
	('smaczny'),
	('ble'),
	('inny');

CREATE TABLE IF NOT EXISTS smell(
	name VARCHAR(255) NOT NULL PRIMARY KEY
);

INSERT INTO smell(name) VALUES
	('pachnący'),
	('śmierdzący'),
	('inny');

CREATE TABLE IF NOT EXISTS package_validation(
	name VARCHAR(255) NOT NULL PRIMARY KEY
);

INSERT INTO package_validation(name) VALUES
	('szczelne'),
	('dziurawe'),
	('inne');

DELIMITER $$

CREATE PROCEDURE show_reports(
	IN starting_date TIMESTAMP,
	IN ending_date TIMESTAMP,
	IN product_name VARCHAR(255)
)
BEGIN
	DECLARE query TEXT;

	SET query = CONCAT(
		'SELECT r.report_id, p.name, r.date, r.production_shift, r.appearance, r.structure, r.taste, r.smell, r.packaging, r.package_validation, r.accepted, CONCAT(u.name, " ", u.surname), r.user_shift, ',
			'MAX(CASE WHEN rm.value_number = 1 THEN rm.value END) AS m1, ',
			'MAX(CASE WHEN rm.value_number = 2 THEN rm.value END) AS m2, ',
			'MAX(CASE WHEN rm.value_number = 3 THEN rm.value END) AS m3, ',
			'MAX(CASE WHEN rm.value_number = 4 THEN rm.value END) AS m4, ',
			'MAX(CASE WHEN rm.value_number = 5 THEN rm.value END) AS m5, ',
			'MAX(CASE WHEN rm.value_number = 6 THEN rm.value END) AS m6, ',
			'MAX(CASE WHEN rm.value_number = 7 THEN rm.value END) AS m7, ',
			'MAX(CASE WHEN rm.value_number = 8 THEN rm.value END) AS m8, ',
			'MAX(CASE WHEN rm.value_number = 9 THEN rm.value END) AS m9, ',
			'MAX(CASE WHEN rm.value_number = 10 THEN rm.value END) AS m10, ',
			'AVG(rm.value) AS average ',
		'FROM reports r JOIN products p ON r.product_id = p.product_id ',
			'JOIN users u ON r.user_id = u.user_id ',
			'JOIN report_masses rm ON r.report_id = rm.report_id ',
		'WHERE r.date BETWEEN ? AND ? AND p.name LIKE ? ',
		'GROUP BY r.report_id, p.name, r.date, r.production_shift, r.appearance, r.structure, r.taste, r.smell, r.packaging, r.package_validation, r.accepted, CONCAT(u.name, " ", u.surname), r.user_shift'
	);

	PREPARE STATEMENT FROM query;

	EXECUTE STATEMENT USING 
		COALESCE(starting_date, '1900-01-01'),
		COALESCE(ending_date, '2100-01-01'),
		COALESCE(product_name, '%');
	
	DEALLOCATE PREPARE STATEMENT;
END$$

DELIMITER ;
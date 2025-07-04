creating database: 
mysql -u root -p 
*enter password*
*in mariaDB console* 
	source src/main/sql/database.sql
	exit

runnnin app:
mvn javafx:run

compressing app to exe:
mvn clean package
*continue in launch4j*
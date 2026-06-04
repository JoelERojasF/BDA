CREATE DATABASE unidad1;
USE unidad1;

/*
alumno:
-nombre 50 varchar
-apellidoPaterno 50 varchar
-apellidoMaterno 50 varchar
-esActivo bit true o false
-esEliminado bit true o false
*/
CREATE TABLE alumnos(
id INT AUTO_INCREMENT PRIMARY KEY,
nombre VARCHAR(50) NOT NULL,
apellidoPaterno VARCHAR(50) NOT NULL,
apellidoMaterno VARCHAR(50) NOT NULL,
esActivo BIT NOT NULL DEFAULT TRUE,
esEliminado BIT NOT NULL DEFAULT FALSE
);
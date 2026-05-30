create database Sistema;
use Sistema;

create table Empleados (
id_Empleado int auto_increment primary key,
Nombre varchar(100) not null,
correo varchar (50) not null
);

INSERT INTO empleados (Nombre, Correo) VALUES ('Oscar Arce', 'oscar@develoteca.com');
INSERT INTO empleados (Nombre, Correo) VALUES ('Juan Pérez', 'juan@correo.com');
INSERT INTO empleados (Nombre, Correo) VALUES ('Maria Lopez', 'maria@correo.com');
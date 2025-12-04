CREATE DATABASE curso;


CREATE TABLE categoria (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
 
);

CREATE TABLE cursos (
    id INT PRIMARY KEY AUTO_INCREMENT,
      id_categoria INT, 
    titulo VARCHAR(150),
    descripcion TEXT,
    FOREIGN KEY (id_categoria) REFERENCES categorias(id)
);

CREATE TABLE estudiantes (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100),
    email VARCHAR(150) UNIQUE,
  
);

CREATE TABLE inscripciones (
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_curso INT,
    id_estudiante INT,
    FOREIGN KEY (id_curso) REFERENCES cursos(id),
    FOREIGN KEY (id_estudiante) REFERENCES estudiantes(id)
);


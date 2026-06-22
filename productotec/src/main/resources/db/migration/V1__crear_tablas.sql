
CREATE TABLE IF NOT EXISTS producto (
                                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                        nombre VARCHAR(255),
                                        marca VARCHAR(255),
                                        precio DOUBLE,
                                        cantidad INT
);

CREATE TABLE IF NOT EXISTS usuarios (
                                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                        username VARCHAR(255),
                                        password VARCHAR(255),
                                        role VARCHAR(255)
);


CREATE TABLE IF NOT EXISTS producto_backup (
                                               id BIGINT,
                                               nombre VARCHAR(255),
                                               marca VARCHAR(255),
                                               precio DOUBLE,
                                               cantidad INT
);

CREATE TABLE IF NOT EXISTS usuarios_backup (
                                               id BIGINT,
                                               username VARCHAR(255),
                                               password VARCHAR(255),
                                               role VARCHAR(255)
);

CREATE TRIGGER backup_productos_trigger AFTER INSERT ON producto FOR EACH ROW INSERT INTO producto_backup (id, nombre, marca, precio, cantidad) VALUES (NEW.id, NEW.nombre, NEW.marca, NEW.precio, NEW.cantidad);

CREATE TRIGGER backup_usuarios_trigger AFTER INSERT ON usuarios FOR EACH ROW INSERT INTO usuarios_backup (id, username, password, role) VALUES (NEW.id, NEW.username, NEW.password, NEW.role);
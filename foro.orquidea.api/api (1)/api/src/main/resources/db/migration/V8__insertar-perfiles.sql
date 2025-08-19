-- Inserción de perfiles base con trazabilidad UX
INSERT INTO perfil (nombre, descripcion) VALUES
('ADMIN', 'Acceso total al sistema. Puede gestionar usuarios, contenidos y configuraciones.'),
('EDITOR', 'Puede crear y modificar contenidos. No tiene acceso a configuración ni usuarios.'),
('USUARIO', 'Acceso limitado a visualización y participación en contenidos.');

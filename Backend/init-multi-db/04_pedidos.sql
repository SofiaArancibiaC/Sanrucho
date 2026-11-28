\c pedidos;


CREATE TABLE pedidos (
    id_pedido SERIAL PRIMARY KEY,
    id_usuario INT NOT NULL, -- Referencia lógica a usuarios.id_usuario
    fecha_compra TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    total NUMERIC(10) NOT NULL,
    estado VARCHAR(50) DEFAULT 'Pendiente',
    codigo_boleta VARCHAR(50),
    envio NUMERIC(10) DEFAULT 0,
    metodo_pago VARCHAR(20),
    tipo_tarjeta VARCHAR(20),
    codigo_seguimiento VARCHAR(50),
    direccion_despacho VARCHAR(255),
    fecha_despacho DATE,
    hora_despacho VARCHAR(10),
    observaciones VARCHAR(500)
);

-- Datos de prueba para Pedidos (totales coherentes con detalle_pedidos)
INSERT INTO pedidos (id_usuario, fecha_compra, total, estado, codigo_boleta, envio) VALUES
(3, '2026-11-10 14:30:00', 25980, 'Pagado', 'B-000001', 0),
(4, '2026-11-11 09:15:00', 13990, 'Enviado', 'B-000002', 0),
(3, '2026-11-12 11:45:00', 17990, 'Pendiente', 'B-000003', 0);



-- 06_detalle_pedidos.sql
-- Microservicio de Pedidos (PostgreSQL)
-- Requiere ejecutar antes 05_pedidos.sql
-- id_producto es una referencia lógica al microservicio de Productos (SIN FOREIGN KEY física)

CREATE TABLE detalle_pedidos (
    id_detalle SERIAL PRIMARY KEY,
    id_pedido INT NOT NULL,
    id_producto INT NOT NULL, -- Referencia lógica a productos.id_producto
    cantidad INT NOT NULL CHECK (cantidad > 0),
    precio_unitario NUMERIC(10) NOT NULL,
    CONSTRAINT fk_pedido
        FOREIGN KEY (id_pedido)
        REFERENCES pedidos (id_pedido)
        ON DELETE CASCADE
);

-- Pedido 1 (Total = 25980): Peluche Hello Kitty (id=1, oferta 19990) + Cuaderno Hello Kitty (id=5, normal 5990)
INSERT INTO detalle_pedidos (id_pedido, id_producto, cantidad, precio_unitario) VALUES
(1, 1, 1, 19990),
(1, 5, 1, 5990);

-- Pedido 2 (Total = 13990): Cartera Badtz-Maru (id=7, normal 13990)
INSERT INTO detalle_pedidos (id_pedido, id_producto, cantidad, precio_unitario) VALUES
(2, 7, 1, 13990);

-- Pedido 3 (Total = 17990): Peluche Kuromi con Capucha (id=2, oferta 17990)
INSERT INTO detalle_pedidos (id_pedido, id_producto, cantidad, precio_unitario) VALUES
(3, 2, 1, 17990);



-- 05_pedidos.sql
-- Microservicio de Pedidos (PostgreSQL)
-- id_usuario es una referencia lógica al microservicio de Usuarios (SIN FOREIGN KEY física)


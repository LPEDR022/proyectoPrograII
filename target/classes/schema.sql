CREATE TABLE IF NOT EXISTS producto (
  idProducto BIGINT PRIMARY KEY AUTO_INCREMENT,
  nombre VARCHAR(120),
  codigo VARCHAR(64),
  imagen VARCHAR(255),
  precio DECIMAL(12,2)
);

CREATE TABLE IF NOT EXISTS shopping_cart (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  codUsuario VARCHAR(64) NOT NULL,
  idProducto BIGINT NOT NULL,
  cantidad INT NOT NULL,
  precioUnitario DECIMAL(12,2) NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_cart_producto FOREIGN KEY (idProducto) REFERENCES producto(idProducto)
);

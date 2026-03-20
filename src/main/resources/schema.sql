CREATE TABLE IF NOT EXISTS product (
    id SERIAL PRIMARY KEY NOT NULL UNIQUE,
    code VARCHAR(50) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(255),
    category VARCHAR(100),
    unit VARCHAR(50),
    price NUMERIC(10,2),
    stock INTEGER,
    state CHAR(1) NOT NULL
);

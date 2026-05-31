-- V1: Creación de la tabla para almacenar la información de los contratos desplegados.

-- Asegura que la extensión pgcrypto (para generar UUIDs) esté disponible.
CREATE EXTENSION IF NOT EXISTS "pgcrypto";


-- Creación de la tabla contract.
CREATE TABLE contract (
    -- Llave primaria de tipo UUID, generada por la base de datos.
    job_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    -- Dirección del contrato una vez desplegado en la blockchain.
    contract_address VARCHAR(255),

    -- Hash de la transacción de despliegue.
    transaction_hash VARCHAR(255),

    -- ID del evento asociado .
    event_id VARCHAR(255) NOT NULL,

    -- Nombre del evento.
    event_name VARCHAR(255) NOT NULL,

    -- Símbolo o "ticker" del token del evento.
    event_symbol VARCHAR(50) NOT NULL,

    -- Cantidad máxima de boletas (NFTs) que se pueden mintear.
    max_supply INTEGER NOT NULL,

    -- Estado del proceso de despliegue (e.g., PENDING, DEPLOYED, FAILED).
    status VARCHAR(50) NOT NULL,

    -- Timestamps para auditoría.
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

COMMENT ON TABLE contract IS 'Almacena el estado y la información de los contratos de eventos desplegados en la blockchain.';
COMMENT ON COLUMN contract.job_id IS 'ID único del trabajo de despliegue, usado para consultar el estado.';
COMMENT ON COLUMN contract.contract_address IS 'Dirección del contrato inteligente una vez que ha sido desplegado exitosamente.';
COMMENT ON COLUMN contract.status IS 'Estado actual del trabajo de despliegue del contrato.';

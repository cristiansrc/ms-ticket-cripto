-- V2: Creación de la tabla para registrar las operaciones de minteo de boletas (NFTs).

-- Creación de la tabla mint.
CREATE TABLE mint (
    -- Llave primaria de tipo UUID, generada por la base de datos.
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    -- Llave foránea que referencia al contrato asociado a este minteo.
    job_id UUID NOT NULL,

    -- id de la transaccion de la compra de la boleta.
    transaccion_id UUID NOT NULL,

    -- Dirección de la billetera a la que se minteará el NFT.
    target_wallet VARCHAR(255) NOT NULL,

    -- Hash de la transacción de minteo en la blockchain.
    tx_hash VARCHAR(255),

    -- Metadatos del NFT (ej. asiento, sección, etc.). Usar JSONB para mejor rendimiento e indexación.
    metadata JSONB,

    -- Estado del proceso de envio (e.g., PENDING, DEPLOYED, FAILED).
    status VARCHAR(50) NOT NULL,

    token_id VARCHAR(78),

    -- Timestamps para auditoría.
    created_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,

    -- Definición de la llave foránea que enlaza con la tabla contract.
    CONSTRAINT fk_contract
        FOREIGN KEY(job_id)
        REFERENCES contract(job_id)
);

COMMENT ON TABLE mint IS 'Registra cada solicitud de minteo de un NFT (boleta) y su estado.';
COMMENT ON COLUMN mint.id IS 'ID único de la operación de minteo.';
COMMENT ON COLUMN mint.transaccion_id IS 'ID único de la transaccion de la compra de la boleta.';
COMMENT ON COLUMN mint.job_id IS 'Referencia al trabajo de despliegue del contrato del evento.';
COMMENT ON COLUMN mint.target_wallet IS 'Dirección de la billetera del destinatario del NFT.';
COMMENT ON COLUMN mint.tx_hash IS 'Hash de la transacción de minteo una vez confirmada en la blockchain.';
COMMENT ON COLUMN mint.metadata IS 'Datos específicos del NFT, como asiento, sección, etc., usualmente en formato JSON.';
COMMENT ON COLUMN mint.token_id IS 'Identificador del token NFT emitido en la blockchain para esta solicitud de mint.';

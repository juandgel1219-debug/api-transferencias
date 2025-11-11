DROP TABLE IF EXISTS transferencia CASCADE;
DROP TABLE IF EXISTS cuenta CASCADE;

CREATE TABLE cuenta (
  id SERIAL PRIMARY KEY,
  numero VARCHAR(32) UNIQUE NOT NULL,
  saldo NUMERIC(14,2) NOT NULL CHECK (saldo >= 0),
  creado_en TIMESTAMP WITHOUT TIME ZONE DEFAULT NOW()
);

CREATE TABLE transferencia (
  id SERIAL PRIMARY KEY,
  id_desde INT NOT NULL,
  id_hasta INT NOT NULL,
  monto NUMERIC(14,2) NOT NULL CHECK (monto > 0),
  estado VARCHAR(16) NOT NULL DEFAULT 'PENDIENTE',
  idempotencia VARCHAR(64) UNIQUE,
  creado_en TIMESTAMP WITHOUT TIME ZONE DEFAULT NOW(),
  CONSTRAINT fk_transf_desde FOREIGN KEY (id_desde) REFERENCES cuenta(id),
  CONSTRAINT fk_transf_hasta FOREIGN KEY (id_hasta) REFERENCES cuenta(id),
  CONSTRAINT chk_cuentas_distintas CHECK (id_desde <> id_hasta)
);

-- Tabelle für Häufigkeiten
CREATE TABLE frequency (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

-- Grundtabelle für Medikamente
CREATE TABLE medikament (
    id BIGSERIAL PRIMARY KEY,
    medikament_name VARCHAR(255) NOT NULL,
    dosierung VARCHAR(100) NOT NULL,
    frequency_id BIGINT REFERENCES frequency(id),
    eingenommen BOOLEAN DEFAULT FALSE,
    erstellt_am TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    aktualisiert_am TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tabelle für Einnahmezeiten
CREATE TABLE einnahme_zeiten (
    id BIGSERIAL PRIMARY KEY,
    medikament_id BIGINT NOT NULL REFERENCES medikament(id) ON DELETE CASCADE,
    uhrzeit TIME NOT NULL,
    wochentag VARCHAR(20) DEFAULT 'taeglich'
);

-- Tabelle für Protokoll
CREATE TABLE einnahme_protokoll (
    id BIGSERIAL PRIMARY KEY,
    medikament_id BIGINT REFERENCES medikament(id) ON DELETE SET NULL,
    medikament_name VARCHAR(255),
    zeitpunkt TIMESTAMP NOT NULL,
    status VARCHAR(50) NOT NULL,
    notiz TEXT,
    erstellt_am TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
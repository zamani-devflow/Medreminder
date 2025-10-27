CREATE TABLE einnahme_protokoll (
  id BIGSERIAL PRIMARY KEY,
  medikament_id BIGINT REFERENCES medikament(id) ON DELETE SET NULL,
  medikament_name VARCHAR(255),
  zeitpunkt TIMESTAMP NOT NULL,
  status VARCHAR(50) NOT NULL,
  notiz TEXT,
  erstellt_am TIMESTAMP DEFAULT CURRENT_TIMESTAMP
  
);

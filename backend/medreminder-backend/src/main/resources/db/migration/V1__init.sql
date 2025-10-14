CREATE TABLE medication (
  id SERIAL PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  dosage VARCHAR(100),
  intake_time TIMESTAMP,
  taken BOOLEAN DEFAULT FALSE,
  created_at TIMESTAMP DEFAULT now(),
  updated_at TIMESTAMP
);

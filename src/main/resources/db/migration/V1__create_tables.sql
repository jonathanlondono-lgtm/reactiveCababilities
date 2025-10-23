DROP TABLE IF EXISTS capability_bootcamp;
DROP TABLE IF EXISTS capabilities;

-- ==========================================
-- Table: capabilities
-- ==========================================
CREATE TABLE capabilities (
    id UUID PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description TEXT
);

-- ==========================================
-- Table: capability_bootcamp
-- ==========================================
CREATE TABLE capability_bootcamp (
    id UUID PRIMARY KEY,
    capability_id UUID NOT NULL,
    bootcamp_id UUID NOT NULL,
    CONSTRAINT fk_capability
        FOREIGN KEY (capability_id)
        REFERENCES capabilities (id)
        ON DELETE CASCADE
);

-- ==========================================
-- Indexes
-- ==========================================
CREATE INDEX idx_capability_bootcamp_capability_id
    ON capability_bootcamp (capability_id);

CREATE INDEX idx_capability_bootcamp_bootcamp_id
    ON capability_bootcamp (bootcamp_id);
CREATE TABLE event (
                       id BIGSERIAL PRIMARY KEY,

                       title VARCHAR(255) NOT NULL,
                       description TEXT,

                       event_date TIMESTAMP,

                       location VARCHAR(255),
                       category VARCHAR(100),

                       is_active BOOLEAN NOT NULL DEFAULT TRUE,

                       created_by VARCHAR(255),
                       last_modified_by VARCHAR(255),

                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                       last_modified_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
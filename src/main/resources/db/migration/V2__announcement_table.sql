CREATE TABLE announcement (
                              id BIGSERIAL PRIMARY KEY,

                              title VARCHAR(255) NOT NULL,
                              body TEXT,

                              priority_level VARCHAR(20) NOT NULL DEFAULT 'MEDIUM',

                              is_active BOOLEAN NOT NULL DEFAULT TRUE,

                              created_by VARCHAR(255),
                              last_modified_by VARCHAR(255),

                              created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                              last_modified_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
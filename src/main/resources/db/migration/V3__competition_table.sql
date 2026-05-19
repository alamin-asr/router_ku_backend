CREATE TABLE competition (
                             id BIGSERIAL PRIMARY KEY,

                             title VARCHAR(255) NOT NULL,
                             description VARCHAR(2000),

                             start_date TIMESTAMP,
                             end_date TIMESTAMP,

                             is_active BOOLEAN NOT NULL DEFAULT TRUE,

                             created_by VARCHAR(255),
                             last_modified_by VARCHAR(255),

                             created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                             last_modified_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
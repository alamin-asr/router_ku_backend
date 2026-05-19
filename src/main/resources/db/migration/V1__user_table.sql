
CREATE SEQUENCE users_id_seq START WITH 1 INCREMENT BY 1;


CREATE TABLE users (
                       id BIGINT PRIMARY KEY DEFAULT nextval('users_id_seq'),

                       name VARCHAR(100) NOT NULL,
                       email VARCHAR(255),
                       password VARCHAR(255),

                       role VARCHAR(50),

                       department VARCHAR(100),
                       batch VARCHAR(50),
                       phone VARCHAR(50),

                       bio TEXT,

                       is_active BOOLEAN NOT NULL DEFAULT TRUE,
                       email_verified BOOLEAN NOT NULL DEFAULT FALSE,

                       joined_date DATE DEFAULT CURRENT_DATE,
                       last_login_date DATE,

                       created_by VARCHAR(255),
                       last_modified_by VARCHAR(255),

                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                       last_modified_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
CREATE TABLE project (
                         id BIGSERIAL PRIMARY KEY,

                         title VARCHAR(255) NOT NULL,
                         description VARCHAR(3000),

                         category VARCHAR(100),

                         github_link VARCHAR(500),
                         demo_link VARCHAR(500),

                         created_by VARCHAR(255),
                         last_modified_by VARCHAR(255),

                         created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                         last_modified_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
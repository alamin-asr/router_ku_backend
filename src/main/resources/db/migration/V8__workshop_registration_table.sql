CREATE TABLE workshop_registration (
                                       id BIGSERIAL PRIMARY KEY,

                                       user_id BIGINT NOT NULL,
                                       workshop_id BIGINT NOT NULL,

                                       registered_at DATE,

                                       created_by VARCHAR(255),
                                       last_modified_by VARCHAR(255),

                                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                       last_modified_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                                       CONSTRAINT fk_workshop_registration_user
                                           FOREIGN KEY (user_id)
                                               REFERENCES users(id)
                                               ON DELETE CASCADE,

                                       CONSTRAINT fk_workshop_registration_workshop
                                           FOREIGN KEY (workshop_id)
                                               REFERENCES workshop(id)
                                               ON DELETE CASCADE,

                                       CONSTRAINT unique_user_workshop
                                           UNIQUE (user_id, workshop_id)
);
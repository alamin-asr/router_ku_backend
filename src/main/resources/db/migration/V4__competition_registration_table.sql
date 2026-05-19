CREATE TABLE competition_registration (
                                          id BIGSERIAL PRIMARY KEY,

                                          user_id BIGINT NOT NULL,
                                          competition_id BIGINT NOT NULL,

                                          registered_at DATE,

                                          created_by VARCHAR(255),
                                          last_modified_by VARCHAR(255),

                                          created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                          last_modified_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                                          CONSTRAINT fk_registration_user
                                              FOREIGN KEY (user_id)
                                                  REFERENCES users(id)
                                                  ON DELETE CASCADE,

                                          CONSTRAINT fk_registration_competition
                                              FOREIGN KEY (competition_id)
                                                  REFERENCES competition(id)
                                                  ON DELETE CASCADE,

                                          CONSTRAINT unique_user_competition
                                              UNIQUE (user_id, competition_id)
);
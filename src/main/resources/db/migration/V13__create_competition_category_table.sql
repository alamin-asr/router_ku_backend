
CREATE TABLE competition_category (
                                      id BIGSERIAL PRIMARY KEY,
                                      category VARCHAR(255),
                                      competition_id BIGINT,

                                      CONSTRAINT fk_competition_category_competition
                                          FOREIGN KEY (competition_id)
                                              REFERENCES competition(id)
                                              ON DELETE CASCADE
);
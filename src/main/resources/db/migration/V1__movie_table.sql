CREATE TABLE countries (
                           id BIGSERIAL PRIMARY KEY,
                           name VARCHAR(100)
);

CREATE TABLE genres (
                        id BIGSERIAL PRIMARY KEY,
                        name VARCHAR(100)
);

CREATE TABLE studios (
                         id BIGSERIAL PRIMARY KEY,
                         name VARCHAR(100)
);

CREATE TABLE actors (
                        id BIGSERIAL PRIMARY KEY,
                        full_name VARCHAR(100),
                        birth_date DATE
);

CREATE TABLE movies (
                        id BIGSERIAL PRIMARY KEY,
                        title VARCHAR(255),
                        year INT,
                        country_id BIGINT,
                        studio_id BIGINT,
                        FOREIGN KEY (country_id) REFERENCES countries(id),
                        FOREIGN KEY (studio_id) REFERENCES studios(id)
);

CREATE TABLE movie_genres (
                              movie_id BIGINT NOT NULL,
                              genre_id BIGINT NOT NULL,
                              PRIMARY KEY (movie_id, genre_id),
                              FOREIGN KEY (movie_id) REFERENCES movies(id) ON DELETE CASCADE,
                              FOREIGN KEY (genre_id) REFERENCES genres(id) ON DELETE CASCADE
);

CREATE TABLE movie_actors (
                              movie_id BIGINT NOT NULL,
                              actor_id BIGINT NOT NULL,
                              PRIMARY KEY (movie_id, actor_id),
                              FOREIGN KEY (movie_id) REFERENCES movies(id) ON DELETE CASCADE,
                              FOREIGN KEY (actor_id) REFERENCES actors(id) ON DELETE CASCADE
);
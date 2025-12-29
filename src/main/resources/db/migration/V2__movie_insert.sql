INSERT INTO countries (name) VALUES ('USA');
INSERT INTO countries (name) VALUES ('UK');
INSERT INTO countries (name) VALUES ('France');

INSERT INTO genres (name) VALUES ('Action');
INSERT INTO genres (name) VALUES ('Drama');
INSERT INTO genres (name) VALUES ('Comedy');
INSERT INTO genres (name) VALUES ('Horror');

INSERT INTO studios (name) VALUES ('Warner Bros.');
INSERT INTO studios (name) VALUES ('Universal Pictures');
INSERT INTO studios (name) VALUES ('Paramount Pictures');

INSERT INTO actors (full_name, birth_date) VALUES ('Leonardo DiCaprio', '1974-11-11');
INSERT INTO actors (full_name, birth_date) VALUES ('Brad Pitt', '1963-12-18');
INSERT INTO actors (full_name, birth_date) VALUES ('Meryl Streep', '1949-06-22');
INSERT INTO actors (full_name, birth_date) VALUES ('Tom Hanks', '1956-07-09');

INSERT INTO movies (title, year, country_id, studio_id)
VALUES ('Inception', 2010, 1, 1); -- USA, Warner Bros.
INSERT INTO movies (title, year, country_id, studio_id)
VALUES ('Fight Club', 1999, 1, 2); -- USA, Universal Pictures
INSERT INTO movies (title, year, country_id, studio_id)
VALUES ('The Iron Lady', 2011, 2, 3); -- UK, Paramount Pictures
INSERT INTO movies (title, year, country_id, studio_id)
VALUES ('Forrest Gump', 1994, 1, 3); -- USA, Paramount Pictures

INSERT INTO movie_genres (movie_id, genre_id) VALUES (1, 1);
INSERT INTO movie_genres (movie_id, genre_id) VALUES (1, 2);

INSERT INTO movie_genres (movie_id, genre_id) VALUES (2, 1);
INSERT INTO movie_genres (movie_id, genre_id) VALUES (2, 2);

INSERT INTO movie_genres (movie_id, genre_id) VALUES (3, 2);

INSERT INTO movie_genres (movie_id, genre_id) VALUES (4, 2);
INSERT INTO movie_genres (movie_id, genre_id) VALUES (4, 3);

INSERT INTO movie_actors (movie_id, actor_id) VALUES (1, 1);

INSERT INTO movie_actors (movie_id, actor_id) VALUES (2, 2);

INSERT INTO movie_actors (movie_id, actor_id) VALUES (3, 3);

INSERT INTO movie_actors (movie_id, actor_id) VALUES (4, 4);

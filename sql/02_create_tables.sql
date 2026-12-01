-- Лабораторная 1.13. Таблицы и тестовые данные (выполнять подключившись к БД music)
SET client_encoding TO 'UTF8';

DROP TABLE IF EXISTS albums, musicians;

-- Музыканты
CREATE TABLE IF NOT EXISTS musicians
(
    id        serial NOT NULL,
    fullname  character varying(100) NOT NULL,
    pseudonym character varying(60),
    birthdate date,
    country   character varying(40),
    CONSTRAINT musicians_pkey PRIMARY KEY (id)
);

-- Альбомы
CREATE TABLE IF NOT EXISTS albums
(
    id          serial NOT NULL,
    musicianid  integer NOT NULL,
    title       character varying(100) NOT NULL,
    releaseyear integer,
    trackscount integer,
    CONSTRAINT albums_pkey PRIMARY KEY (id),
    CONSTRAINT albums_musicianid_fkey FOREIGN KEY (musicianid)
        REFERENCES public.musicians (id)
);

-- Тестовые данные: музыканты
INSERT INTO musicians (fullname, pseudonym, birthdate, country) VALUES
('Меркьюри Фредди Фаррух',      'Фредди Меркьюри', '1946-09-05', 'Великобритания'),
('Гребенщиков Борис Борисович', 'БГ',              '1953-11-27', 'Россия'),
('Цой Виктор Робертович',       'Виктор Цой',      '1962-06-21', 'СССР'),
('Джонс Дэвид Роберт',          'Дэвид Боуи',      '1947-01-08', 'Великобритания'),
('Нельсон Принс Роджерс',       'Принс',           '1958-06-07', 'США'),
('Шнуров Сергей Владимирович',  'Шнур',            '1973-04-13', 'Россия'),
('Маккартни Джеймс Пол',        'Пол Маккартни',   '1942-06-18', 'Великобритания'),
('Шевчук Юрий Юлианович',       'Юрий Шевчук',     '1957-05-16', 'Россия');

-- Тестовые данные: альбомы (musicianid — id музыканта)
INSERT INTO albums (musicianid, title, releaseyear, trackscount) VALUES
(1, 'A Night at the Opera',                    1975, 12),
(2, 'Радио Африка',                            1983, 10),
(3, 'Группа крови',                            1988,  9),
(4, 'The Rise and Fall of Ziggy Stardust',     1972, 11),
(5, 'Purple Rain',                             1984,  9),
(7, 'Ram',                                     1971, 12);

SELECT * FROM musicians;
SELECT * FROM albums;

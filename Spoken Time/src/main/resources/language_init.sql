DROP TABLE IF EXISTS MINUTES_TO_WORDS;

CREATE TABLE MINUTES_TO_WORDS
(
    id                  SERIAL PRIMARY KEY,
    minute_value        INTEGER      NOT NULL,
    language_code       VARCHAR(2)   NOT NULL,
    word_representation VARCHAR(100) NOT NULL,
    created_at          TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at          TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_MINUTES_TO_WORDS_minute_lang ON MINUTES_TO_WORDS (minute_value, language_code);


-- Insert basic minute values
INSERT INTO MINUTES_TO_WORDS (minute_value, language_code, word_representation)
VALUES (0, 'en', 'o''clock')
     , (1, 'en', 'one minute past')
     , (2, 'en', 'two minutes past')
     , (3, 'en', 'three minutes past')
     , (4, 'en', 'four minutes past')
     , (5, 'en', 'five minutes past')
     , (6, 'en', 'six minutes past')
     , (7, 'en', 'seven minutes past')
     , (8, 'en', 'eight minutes past')
     , (9, 'en', 'nine minutes past')
     , (10, 'en', 'ten minutes past')
     , (15, 'en', 'quarter past')
     , (20, 'en', 'twenty minutes past')
     , (25, 'en', 'twenty-five minutes past')
     , (30, 'en', 'half past')
     , (35, 'en', 'twenty-five minutes to')
     , (40, 'en', 'twenty minutes to')
     , (45, 'en', 'quarter to')
     , (50, 'en', 'ten minutes to')
     , (55, 'en', 'five minutes to')
     , (11, 'en', 'eleven minutes past')
     , (12, 'en', 'twelve minutes past')
     , (13, 'en', 'thirteen minutes past')
     , (14, 'en', 'fourteen minutes past')
     , (16, 'en', 'sixteen minutes past')
     , (17, 'en', 'seventeen minutes past')
     , (18, 'en', 'eighteen minutes past')
     , (19, 'en', 'nineteen minutes past')
     , (21, 'en', 'twenty-one minutes past')
     , (22, 'en', 'twenty-two minutes past')
     , (23, 'en', 'twenty-three minutes past')
     , (24, 'en', 'twenty-four minutes past')
     , (26, 'en', 'twenty-six minutes past')
     , (27, 'en', 'twenty-seven minutes past')
     , (28, 'en', 'twenty-eight minutes past')
     , (29, 'en', 'twenty-nine minutes past')
     , (31, 'en', 'twenty-nine minutes to')
     , (32, 'en', 'twenty-eight minutes to')
     , (33, 'en', 'twenty-seven minutes to')
     , (34, 'en', 'twenty-six minutes to')
     , (36, 'en', 'twenty-four minutes to')
     , (37, 'en', 'twenty-three minutes to')
     , (38, 'en', 'twenty-two minutes to')
     , (39, 'en', 'twenty-one minutes to')
     , (41, 'en', 'nineteen minutes to')
     , (42, 'en', 'eighteen minutes to')
     , (43, 'en', 'seventeen minutes to')
     , (44, 'en', 'sixteen minutes to')
     , (46, 'en', 'fourteen minutes to')
     , (47, 'en', 'thirteen minutes to')
     , (48, 'en', 'twelve minutes to')
     , (49, 'en', 'eleven minutes to')
     , (51, 'en', 'nine minutes to')
     , (52, 'en', 'eight minutes to')
     , (53, 'en', 'seven minutes to')
     , (54, 'en', 'six minutes to')
     , (56, 'en', 'four minutes to')
     , (57, 'en', 'three minutes to')
     , (58, 'en', 'two minutes to')
     , (59, 'en', 'one minute to');


-- French translations
INSERT INTO MINUTES_TO_WORDS (minute_value, language_code, word_representation)
VALUES (0, 'fr', 'heures')
     , (1, 'fr', 'une minute')
     , (2, 'fr', 'deux minutes')
     , (3, 'fr', 'trois minutes')
     , (4, 'fr', 'quatre minutes')
     , (5, 'fr', 'cinq minutes')
     , (6, 'fr', 'six minutes')
     , (7, 'fr', 'sept minutes')
     , (8, 'fr', 'huit minutes')
     , (9, 'fr', 'neuf minutes')
     , (10, 'fr', 'dix minutes')
     , (15, 'fr', 'et quart')
     , (20, 'fr', 'vingt minutes')
     , (25, 'fr', 'vingt-cinq minutes')
     , (30, 'fr', 'et demie')
     , (35, 'fr', 'moins vingt-cinq')
     , (40, 'fr', 'moins vingt')
     , (45, 'fr', 'moins le quart')
     , (50, 'fr', 'moins dix')
     , (55, 'fr', 'moins cinq')
     , (11, 'fr', 'onze minutes')
     , (12, 'fr', 'douze minutes')
     , (13, 'fr', 'treize minutes')
     , (14, 'fr', 'quatorze minutes')
     , (16, 'fr', 'seize minutes')
     , (17, 'fr', 'dix-sept minutes')
     , (18, 'fr', 'dix-huit minutes')
     , (19, 'fr', 'dix-neuf minutes')
     , (21, 'fr', 'vingt-et-une minutes')
     , (22, 'fr', 'vingt-deux minutes')
     , (23, 'fr', 'vingt-trois minutes')
     , (24, 'fr', 'vingt-quatre minutes')
     , (26, 'fr', 'vingt-six minutes')
     , (27, 'fr', 'vingt-sept minutes')
     , (28, 'fr', 'vingt-huit minutes')
     , (29, 'fr', 'vingt-neuf minutes')
     , (31, 'fr', 'moins vingt-neuf')
     , (32, 'fr', 'moins vingt-huit')
     , (33, 'fr', 'moins vingt-sept')
     , (34, 'fr', 'moins vingt-six')
     , (36, 'fr', 'moins vingt-quatre')
     , (37, 'fr', 'moins vingt-trois')
     , (38, 'fr', 'moins vingt-deux')
     , (39, 'fr', 'moins vingt-et-une')
     , (41, 'fr', 'moins dix-neuf')
     , (42, 'fr', 'moins dix-huit')
     , (43, 'fr', 'moins dix-sept')
     , (44, 'fr', 'moins seize')
     , (46, 'fr', 'moins quatorze')
     , (47, 'fr', 'moins treize')
     , (48, 'fr', 'moins douze')
     , (49, 'fr', 'moins onze')
     , (51, 'fr', 'moins neuf')
     , (52, 'fr', 'moins huit')
     , (53, 'fr', 'moins sept')
     , (54, 'fr', 'moins six')
     , (56, 'fr', 'moins quatre')
     , (57, 'fr', 'moins trois')
     , (58, 'fr', 'moins deux')
     , (59, 'fr', 'moins une');


-- Spanish translations
INSERT INTO MINUTES_TO_WORDS (minute_value, language_code, word_representation)
VALUES (0, 'es', 'en punto')
     , (1, 'es', 'un minuto')
     , (2, 'es', 'dos minutos')
     , (3, 'es', 'tres minutos')
     , (4, 'es', 'cuatro minutos')
     , (5, 'es', 'cinco minutos')
     , (6, 'es', 'seis minutos')
     , (7, 'es', 'siete minutos')
     , (8, 'es', 'ocho minutos')
     , (9, 'es', 'nueve minutos')
     , (10, 'es', 'diez minutos')
     , (15, 'es', 'cuarto')
     , (20, 'es', 'veinte minutos')
     , (25, 'es', 'veinticinco minutos')
     , (30, 'es', 'media')
     , (35, 'es', 'menos veinticinco')
     , (40, 'es', 'menos veinte')
     , (45, 'es', 'menos cuarto')
     , (50, 'es', 'menos diez')
     , (55, 'es', 'menos cinco')
     , (11, 'es', 'once minutos')
     , (12, 'es', 'doce minutos')
     , (13, 'es', 'trece minutos')
     , (14, 'es', 'catorce minutos')
     , (16, 'es', 'dieciséis minutos')
     , (17, 'es', 'diecisiete minutos')
     , (18, 'es', 'dieciocho minutos')
     , (19, 'es', 'diecinueve minutos')
     , (21, 'es', 'veintiún minutos')
     , (22, 'es', 'veintidós minutos')
     , (23, 'es', 'veintitrés minutos')
     , (24, 'es', 'veinticuatro minutos')
     , (26, 'es', 'veintiséis minutos')
     , (27, 'es', 'veintisiete minutos')
     , (28, 'es', 'veintiocho minutos')
     , (29, 'es', 'veintinueve minutos')
     , (31, 'es', 'menos veintinueve')
     , (32, 'es', 'menos veintiocho')
     , (33, 'es', 'menos veintisiete')
     , (34, 'es', 'menos veintiséis')
     , (36, 'es', 'menos veinticuatro')
     , (37, 'es', 'menos veintitrés')
     , (38, 'es', 'menos veintidós')
     , (39, 'es', 'menos veintiuno')
     , (41, 'es', 'menos diecinueve')
     , (42, 'es', 'menos dieciocho')
     , (43, 'es', 'menos diecisiete')
     , (44, 'es', 'menos dieciséis')
     , (46, 'es', 'menos catorce')
     , (47, 'es', 'menos trece')
     , (48, 'es', 'menos doce')
     , (49, 'es', 'menos once')
     , (51, 'es', 'menos nueve')
     , (52, 'es', 'menos ocho')
     , (53, 'es', 'menos siete')
     , (54, 'es', 'menos seis')
     , (56, 'es', 'menos cuatro')
     , (57, 'es', 'menos tres')
     , (58, 'es', 'menos dos')
     , (59, 'es', 'menos uno');

INSERT INTO MINUTES_TO_WORDS (minute_value, language_code, word_representation)
VALUES (0, 'en', 'o''clock')
     , (0, 'fr', 'heures')
     , (0, 'es', 'en punto');


Drop Table IF EXISTS HOURS_TO_WORDS;
CREATE TABLE HOURS_TO_WORDS
(
    id                  SERIAL PRIMARY KEY,
    hour_value          INTEGER      NOT NULL ,
    language_code       VARCHAR(2)   NOT NULL,
    word_representation VARCHAR(100) NOT NULL,
    created_at          TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at          TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);


CREATE INDEX idx_HOURS_TO_WORDS_hour_lang ON HOURS_TO_WORDS (hour_value, language_code);
-- English hours
INSERT INTO HOURS_TO_WORDS (hour_value, language_code, word_representation)
VALUES (1, 'en', 'one')
     , (2, 'en', 'two')
     , (3, 'en', 'three')
     , (4, 'en', 'four')
     , (5, 'en', 'five')
     , (6, 'en', 'six')
     , (7, 'en', 'seven')
     , (8, 'en', 'eight')
     , (9, 'en', 'nine')
     , (10, 'en', 'ten')
     , (11, 'en', 'eleven');

-- French hours
INSERT INTO HOURS_TO_WORDS (hour_value, language_code, word_representation)
VALUES (1, 'fr', 'une')
     , (2, 'fr', 'deux')
     , (3, 'fr', 'trois')
     , (4, 'fr', 'quatre')
     , (5, 'fr', 'cinq')
     , (6, 'fr', 'six')
     , (7, 'fr', 'sept')
     , (8, 'fr', 'huit')
     , (9, 'fr', 'neuf')
     , (10, 'fr', 'dix')
     , (11, 'fr', 'onze');

-- Spanish hours
INSERT INTO HOURS_TO_WORDS (hour_value, language_code, word_representation)
VALUES (1, 'es', 'una')
     , (2, 'es', 'dos')
     , (3, 'es', 'tres')
     , (4, 'es', 'cuatro')
     , (5, 'es', 'cinco')
     , (6, 'es', 'seis')
     , (7, 'es', 'siete')
     , (8, 'es', 'ocho')
     , (9, 'es', 'nueve')
     , (10, 'es', 'diez')
     , (11, 'es', 'once');
-- Map 13-23 to 1-11 (12-hour format)
INSERT INTO HOURS_TO_WORDS (hour_value, language_code, word_representation)
VALUES (13, 'en', 'one')
     , (14, 'en', 'two')
     , (15, 'en', 'three')
     , (16, 'en', 'four')
     , (17, 'en', 'five')
     , (18, 'en', 'six')
     , (19, 'en', 'seven')
     , (20, 'en', 'eight')
     , (21, 'en', 'nine')
     , (22, 'en', 'ten')
     , (23, 'en', 'eleven')
     -- French
     , (13, 'fr', 'une')
     , (14, 'fr', 'deux')
     , (15, 'fr', 'trois')
     , (16, 'fr', 'quatre')
     , (17, 'fr', 'cinq')
     , (18, 'fr', 'six')
     , (19, 'fr', 'sept')
     , (20, 'fr', 'huit')
     , (21, 'fr', 'neuf')
     , (22, 'fr', 'dix')
     , (23, 'fr', 'onze')
     -- Spanish
     , (13, 'es', 'una')
     , (14, 'es', 'dos')
     , (15, 'es', 'tres')
     , (16, 'es', 'cuatro')
     , (17, 'es', 'cinco')
     , (18, 'es', 'seis')
     , (19, 'es', 'siete')
     , (20, 'es', 'ocho')
     , (21, 'es', 'nueve')
     , (22, 'es', 'diez')
     , (23, 'es', 'once');


-- Insert period-specific words for each language
INSERT INTO HOURS_TO_WORDS (hour_value, language_code, word_representation)
VALUES
    -- English
    (1000, 'en', 'midnight'),
    (1200, 'en', 'noon'),
    -- French
    (1000, 'fr', 'minuit'),
    (1200, 'fr', 'midi'),
    -- Spanish
    (1000, 'es', 'medianoche'),
    (1200, 'es', 'mediodía');

-- Add hour 12 for all supported languages
INSERT INTO HOURS_TO_WORDS (hour_value, language_code, word_representation)
VALUES (12, 'en', 'twelve')
     , (12, 'fr', 'douze')
     , (12, 'es', 'doce')
     -- Map 24 (midnight) to 12 for 12-hour format
     , (0, 'en', 'twelve')
     , (0, 'fr', 'douze')
     , (0, 'es', 'doce');
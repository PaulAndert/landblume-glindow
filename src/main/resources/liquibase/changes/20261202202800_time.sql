--liquibase formatted sql
--changeset PAUL_ANDERT:1 labels:tme_time endDelimiter:/

CREATE TABLE ${schema}.tme_time (
    tme_id INT GENERATED ALWAYS AS IDENTITY,
    activ_from DATE NOT NULL,
    activ_until DATE NOT NULL,
    monday TEXT NOT NULL,
    tuesday TEXT NOT NULL,
    wednesday TEXT NOT NULL,
    thursday TEXT NOT NULL,
    friday TEXT NOT NULL,
    saturday TEXT NOT NULL,
    sunday TEXT NOT NULL,
    CONSTRAINT pk_tme_time PRIMARY KEY (tme_id)
);

COMMENT ON TABLE ${schema}.tme_time IS 'table for storing vacation entries';
COMMENT ON COLUMN ${schema}.tme_time.tme_id IS 'primary key of the table';
COMMENT ON COLUMN ${schema}.tme_time.activ_from IS 'date from when this entry should be displayed';
COMMENT ON COLUMN ${schema}.tme_time.activ_until IS 'date until when this entry should be displayed';
COMMENT ON COLUMN ${schema}.tme_time.monday IS 'opening times for the day monday';
COMMENT ON COLUMN ${schema}.tme_time.tuesday IS 'opening times for the day tuesday';
COMMENT ON COLUMN ${schema}.tme_time.wednesday IS 'opening times for the day wednesday';
COMMENT ON COLUMN ${schema}.tme_time.thursday IS 'opening times for the day thursday';
COMMENT ON COLUMN ${schema}.tme_time.friday IS 'opening times for the day friday';
COMMENT ON COLUMN ${schema}.tme_time.saturday IS 'opening times for the day saturday';
COMMENT ON COLUMN ${schema}.tme_time.sunday IS 'opening times for the day sunday';

INSERT INTO ${schema}.tme_time (activ_from, activ_until, monday, tuesday,
                                wednesday, thursday, friday, saturday, sunday) VALUES
('1970-01-01', '3000-01-01', 'Geschlossen', '08:30 - 13:00',
 '08:30 - 13:00', '08:30 - 18:00', '08:30 - 18:00',
 '08:30 - 13:00', 'Geschlossen');

/
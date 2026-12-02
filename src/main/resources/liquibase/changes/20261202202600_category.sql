--liquibase formatted sql
--changeset PAUL_ANDERT:1 labels:cat_category endDelimiter:/

CREATE TABLE ${schema}.cat_category (
    cat_id INT GENERATED ALWAYS AS IDENTITY,
    name VARCHAR(100) NOT NULL,
    CONSTRAINT pk_cat_category PRIMARY KEY (cat_id)
);

COMMENT ON TABLE ${schema}.cat_category IS 'table for storing category entries';
COMMENT ON COLUMN ${schema}.cat_category.cat_id IS 'primary key of the table';
COMMENT ON COLUMN ${schema}.cat_category.name IS 'descriptiv value of this entry';

INSERT INTO ${schema}.cat_category (name) VALUES
('TODO');

/
--liquibase formatted sql
--changeset PAUL_ANDERT:1 labels:img_image endDelimiter:/

CREATE TABLE ${schema}.img_image (
    img_id INT GENERATED ALWAYS AS IDENTITY,
    filename TEXT NOT NULL,
    description TEXT NOT NULL,
    datum DATE NOT NULL,
    cat_id INT NOT NULL,
    CONSTRAINT pk_img_image PRIMARY KEY (img_id),
    CONSTRAINT fk_cat_category FOREIGN KEY (cat_id) REFERENCES ${schema}.cat_category(cat_id)
);

COMMENT ON TABLE ${schema}.img_image IS 'table for storing additional image data';
COMMENT ON COLUMN ${schema}.img_image.img_id IS 'primary key of the table';
COMMENT ON COLUMN ${schema}.img_image.filename IS 'name of this entry';
COMMENT ON COLUMN ${schema}.img_image.description IS 'more elaborate description of this entry';
COMMENT ON COLUMN ${schema}.img_image.datum IS 'creation date of this entry';
COMMENT ON COLUMN ${schema}.img_image.cat_id IS 'id of connected category';

/
CREATE TABLE shelters (
    id             BIGINT        NOT NULL AUTO_INCREMENT,
    name           VARCHAR(100)  NOT NULL,
    people_served  INT           NOT NULL DEFAULT 0,
    capacity       INT           NOT NULL,
    active         TINYINT(1)    NOT NULL DEFAULT 1,

    street         VARCHAR(100)  NOT NULL,
    number         VARCHAR(20),
    district       VARCHAR(100)  NOT NULL,
    city           VARCHAR(100)  NOT NULL,
    state          CHAR(2)       NOT NULL,
    zip_code       VARCHAR(9)    NOT NULL,
    latitude       DECIMAL(10,8),
    longitude      DECIMAL(11,8),

    PRIMARY KEY (id)
);

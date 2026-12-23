CREATE TABLE user_details (
                          user_id        varchar(30)  PRIMARY KEY,
                          password       varchar(100) NOT NULL,
                          nic            varchar(30),
                          email          varchar(30),
                          role           varchar(20)  NOT NULL,
                          phn_no         varchar(20),
                          register_date  date         NOT NULL DEFAULT CURRENT_DATE,
                          active         boolean      NOT NULL DEFAULT true
);
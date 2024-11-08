create table address_entity
(
    id           bigint auto_increment
        primary key,
    city         varchar(255) null,
    postcode     varchar(255) null,
    streetname   varchar(255) null,
    streetnumber bigint       null
);
create table users (
    id bigint PRIMARY KEY GENERATED ALWAYS AS IDENTITY,
    name varchar(100) not null,
    email varchar(254) not null unique,
    password varchar(255) not null,
    is_blocked boolean not null default false,
    last_access timestamp,
    created_at timestamp not null,
    updated_at timestamp not null
);

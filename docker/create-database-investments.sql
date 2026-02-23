CREATE USER "pg-investments" WITH PASSWORD 'investments-password';

CREATE DATABASE "investments-db";

ALTER DATABASE "investments-db" OWNER TO "pg-investments";
-- Execute este arquivo como administrador e troque a senha antes do uso.
CREATE DATABASE IF NOT EXISTS astatinecore
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

CREATE USER IF NOT EXISTS 'astatinecore'@'localhost'
    IDENTIFIED BY 'CHANGE_THIS_STRONG_PASSWORD';

GRANT SELECT, INSERT, UPDATE, DELETE, CREATE, ALTER, INDEX
    ON astatinecore.*
    TO 'astatinecore'@'localhost';

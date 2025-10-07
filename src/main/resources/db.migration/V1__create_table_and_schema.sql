CREATE SCHEMA IF NOT EXISTS schema_quote;

CREATE TABLE schema_quote.quote (
                                   id UUID PRIMARY KEY,
                                   quote VARCHAR(2048) NOT NULL,
                                   hash VARCHAR(255),
                                   author VARCHAR(255)
                                   );
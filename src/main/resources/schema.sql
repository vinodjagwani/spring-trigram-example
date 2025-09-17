-- Enable pg_trgm extension (safe, idempotent)
CREATE EXTENSION IF NOT EXISTS pg_trgm;

-- Drop index if it exists
DROP INDEX IF EXISTS idx_products_name_trgm;

-- Drop table if it exists
DROP TABLE IF EXISTS public.product;

-- Recreate table
CREATE TABLE public.product (
    id BIGINT PRIMARY KEY,
    name VARCHAR NULL,
    description VARCHAR NULL
);

-- Recreate trigram index
CREATE INDEX idx_products_name_trgm
    ON public.product USING gin (name gin_trgm_ops);


DO
$$
    BEGIN
        IF NOT EXISTS (
            SELECT FROM pg_database WHERE datname = 'product_db'
        ) THEN
            CREATE DATABASE product_db;
        END IF;
    END
$$;
DO
$$
    BEGIN
        IF NOT EXISTS (
            SELECT FROM pg_database WHERE datname = 'shopping_cart_db'
        ) THEN
            CREATE DATABASE shopping_cart_db;
        END IF;
    END
$$;

DO
$$
    BEGIN
        IF NOT EXISTS (
            SELECT FROM pg_database WHERE datname = 'user_db'
        ) THEN
            CREATE DATABASE user_db;
        END IF;
    END
$$;


CREATE EXTENSION IF NOT EXISTS pgcrypto;

CREATE TABLE cybercafe (
    cyber_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    cyber_name VARCHAR(255) NOT NULL UNIQUE,
    cyber_created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE app_user (
    user_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_cyber_id UUID NOT NULL,
    user_ref VARCHAR(255) NOT NULL,
    user_firstname VARCHAR(255) NOT NULL,
    user_lastname VARCHAR(255) NOT NULL,
    user_email VARCHAR(255) NOT NULL,
    user_role VARCHAR(20) NOT NULL,
    user_password VARCHAR(255) NOT NULL,
    user_created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_app_user_cyber
        FOREIGN KEY (user_cyber_id) REFERENCES cybercafe (cyber_id),
    CONSTRAINT ck_app_user_role
        CHECK (user_role IN ('MANAGER', 'CASHIER')),
    CONSTRAINT uq_app_user_ref_per_cyber
        UNIQUE (user_cyber_id, user_ref)
);

CREATE UNIQUE INDEX ux_app_user_one_manager_per_cyber
    ON app_user (user_cyber_id)
    WHERE user_role = 'MANAGER';

CREATE TABLE client (
    client_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    client_cyber_id UUID NOT NULL,
    client_name VARCHAR(255) NOT NULL,
    client_created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_client_cyber
        FOREIGN KEY (client_cyber_id) REFERENCES cybercafe (cyber_id),
    CONSTRAINT uq_client_name_per_cyber
        UNIQUE (client_cyber_id, client_name)
);

CREATE TABLE identification_card (
    identification_card_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    identification_card_cyber_id UUID NOT NULL,
    identification_card_code VARCHAR(10) NOT NULL,
    CONSTRAINT fk_identification_card_cyber
        FOREIGN KEY (identification_card_cyber_id) REFERENCES cybercafe (cyber_id),
    CONSTRAINT uq_identification_card_code_per_cyber
        UNIQUE (identification_card_cyber_id, identification_card_code)
);

CREATE TABLE tariff (
    tariff_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    tariff_cyber_id UUID NOT NULL,
    tariff_hourly_rate NUMERIC(19, 6) NOT NULL,
    tariff_effective_from TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_tariff_cyber
        FOREIGN KEY (tariff_cyber_id) REFERENCES cybercafe (cyber_id),
    CONSTRAINT ck_tariff_hourly_rate_positive
        CHECK (tariff_hourly_rate > 0)
);

CREATE TABLE connection_session (
    session_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    session_user_id UUID NOT NULL,
    session_client_id UUID NOT NULL,
    session_identification_card_id UUID NOT NULL,
    session_tariff_id UUID NOT NULL,
    session_start_time TIMESTAMPTZ,
    session_end_time TIMESTAMPTZ,
    session_planned_duration INTEGER NOT NULL,
    session_status VARCHAR(20) NOT NULL,
    session_created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_session_user
        FOREIGN KEY (session_user_id) REFERENCES app_user (user_id),
    CONSTRAINT fk_session_client
        FOREIGN KEY (session_client_id) REFERENCES client (client_id),
    CONSTRAINT fk_session_identification_card
        FOREIGN KEY (session_identification_card_id) REFERENCES identification_card (identification_card_id),
    CONSTRAINT fk_session_tariff
        FOREIGN KEY (session_tariff_id) REFERENCES tariff (tariff_id),
    CONSTRAINT ck_session_planned_duration_positive
        CHECK (session_planned_duration > 0),
    CONSTRAINT ck_session_status
        CHECK (session_status IN ('PENDING', 'ACTIVE', 'COMPLETED', 'EXPIRED', 'CANCELLED')),
    CONSTRAINT ck_session_dates_by_status
        CHECK (
            (session_status = 'PENDING' AND session_start_time IS NULL AND session_end_time IS NULL)
            OR (session_status = 'ACTIVE' AND session_start_time IS NOT NULL AND session_end_time IS NULL)
            OR (session_status IN ('COMPLETED', 'EXPIRED') AND session_start_time IS NOT NULL AND session_end_time IS NOT NULL)
            OR (session_status = 'CANCELLED' AND session_start_time IS NULL AND session_end_time IS NULL)
        ),
    CONSTRAINT ck_session_end_after_start
        CHECK (session_end_time IS NULL OR session_start_time IS NULL OR session_end_time >= session_start_time)
);

CREATE UNIQUE INDEX ux_card_one_pending_or_active_session
    ON connection_session (session_identification_card_id)
    WHERE session_status IN ('PENDING', 'ACTIVE');

CREATE TABLE payment (
    payment_id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    payment_session_id UUID NOT NULL,
    payment_user_id UUID NOT NULL,
    payment_amount NUMERIC(19, 6) NOT NULL,
    payment_mode VARCHAR(20) NOT NULL DEFAULT 'CASH',
    payment_created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_payment_session
        FOREIGN KEY (payment_session_id) REFERENCES connection_session (session_id),
    CONSTRAINT fk_payment_user
        FOREIGN KEY (payment_user_id) REFERENCES app_user (user_id),
    CONSTRAINT ck_payment_amount_positive
        CHECK (payment_amount > 0),
    CONSTRAINT ck_payment_mode_cash
        CHECK (payment_mode = 'CASH')
);

# MLD du Cybercafe Behenjy

## Relations

```text
cybercafe(
    cyber_id PK,
    cyber_name UNIQUE,
    cyber_created_at
)

app_user(
    user_id PK,
    user_cyber_id FK -> cybercafe.cyber_id,
    user_ref,
    user_firstname,
    user_lastname,
    user_email,
    user_role,
    user_password,
    user_created_at,
    UNIQUE(user_cyber_id, user_ref)
)

client(
    client_id PK,
    client_cyber_id FK -> cybercafe.cyber_id,
    client_name,
    client_created_at,
    UNIQUE(client_cyber_id, client_name)
)

identification_card(
    identification_card_id PK,
    identification_card_cyber_id FK -> cybercafe.cyber_id,
    identification_card_code,
    UNIQUE(identification_card_cyber_id, identification_card_code)
)

tariff(
    tariff_id PK,
    tariff_cyber_id FK -> cybercafe.cyber_id,
    tariff_hourly_rate,
    tariff_effective_from
)

connection_session(
    session_id PK,
    session_user_id FK -> app_user.user_id,
    session_client_id FK -> client.client_id,
    session_identification_card_id FK -> identification_card.identification_card_id,
    session_tariff_id FK -> tariff.tariff_id,
    session_start_time,
    session_end_time,
    session_planned_duration,
    session_status,
    session_created_at
)

payment(
    payment_id PK,
    payment_session_id FK -> connection_session.session_id,
    payment_user_id FK -> app_user.user_id,
    payment_amount,
    payment_mode,
    payment_created_at
)
```

## Donnees calculees

- `session_total_due` est calcule a partir de la duree facturable et du tarif conserve dans la session.
- Le montant payable est arrondi a la coupure de `100 MGA` avec la regle `HALF_UP`.
- `session_payment_status` est calcule a partir de la somme des paiements et n'est pas stocke.

## Regles d'integrite

- Un cyber possede exactement un utilisateur avec le role `MANAGER`.
- Une carte n'est pas attribuee definitivement a un client : son association avec un client existe uniquement dans `connection_session`.
- Une carte ne peut pas etre utilisee par plusieurs sessions `PENDING` ou `ACTIVE` simultanement.
- Le cyber d'une session est deduit de son utilisateur. Le service doit verifier que le client, la carte et le tarif appartiennent au meme cyber.

# RÈGLE DE GESTION DU CYBERCAFÉ BEHENJY

## Cybers

- **RG1:** Un cyber est identifié par un identifiant unique. On connaît son nom.
- **RG1.a:** Un cyber possède un ou plusieurs utilisateurs.
- **RG1.b:** Un cyber possède exactement un manager.
- **RG1.c:** Un utilisateur appartient à un seul cyber.
- **RG1.d:** Les clients, cartes d'identification, tarifs et sessions sont propres au cyber auquel ils appartiennent.

## Utilisateurs

- **RG2:** Un utilisateur est identifié par un code unique. On connaît son nom, son prénom, son rôle, son adresse e-mail et son mot de passe.
- **RG2.e:** Le code d'un utilisateur est unique dans son cyber. Deux cybers différents peuvent utiliser le même code utilisateur.
- **RG2.a:** Un utilisateur est soit un manager soit un caissier.
- **RG2.b:** Un seul utilisateur par cyber peut avoir le rôle de manager.
- **RG2.c:** Seul le manager est chargé de gérer les tarifs de connexion.
- **RG2.d:** Un utilisateur peut gérer plusieurs sessions de connexion et plusieurs paiements, ou aucun.

## Clients et cartes d’identification

- **RG3:** Un client est identifié par son prénom enregistré comme nom d'identification. Ce nom est unique dans son cyber.
- **RG3.a:** Lorsqu’un prénom est déjà utilisé dans le cyber, l’utilisateur demande au client de choisir un autre nom suffisamment distinctif, par exemple « RakotoTsarafara » au lieu de « Rakoto ».
- **RG4:** Une carte d'accès est identifiée par un code unique dans son cyber.
- **RG4.a:** Une carte d'accès n'est pas attribuée définitivement à un client. Elle est attribuée uniquement à un client dans le cadre d'une session, et un même client peut utiliser une carte différente pour chacune de ses sessions.

## Sessions

- **RG5:** Pour une session, on connaît sa date et heure de début, sa date et heure de fin, sa durée prévue en minutes et son statut. Son statut de paiement est calculé à partir de ses paiements.
- **RG5.a:** Une session est gérée par exactement un utilisateur.
- **RG5.b:** Une session concerne exactement un client.
- **RG5.c:** Un client effectue une ou plusieurs sessions.
- **RG5.d:** Une session utilise exactement une carte d'accès.
- **RG5.e:** Une carte d'accès peut être utilisée dans plusieurs sessions, ou dans aucune, mais ne peut pas être utilisée par plusieurs sessions actives simultanément.
- **RG5.f:** Une session possède une durée prévue en minutes. Les sessions à durée libre ne sont pas prises en charge.
- **RG5.g:** Une session en attente (`PENDING`) n'a pas encore de date de début.
- **RG5.h:** Une session active (`ACTIVE`) possède une date de début et n'a pas encore de date de fin.
- **RG5.i:** Une session terminée (`COMPLETED`) ou expirée (`EXPIRED`) possède une date de début et une date de fin.
- **RG5.j:** Une session annulée (`CANCELLED`) ne peut pas être démarrée ni terminée.
- **RG5.k:** Une session peut être annulée avant son démarrage.
- **RG5.l:** Une session active ne peut pas être annulée.
- **RG5.m:** Une session possède un statut: en attente, active, terminée, expirée ou annulée.
- **RG5.n:** Une session ne peut pas avoir une date de fin antérieure à sa date de début.
- **RG5.o:** Une session utilise le tarif applicable au moment de son démarrage. Le tarif utilisé est conservé avec la session.
- **RG5.p:** Le montant total dû n'est pas stocké. Il est calculé à partir de la durée facturable et du tarif conservé dans la session.
- **RG5.q:** Le montant total dû est calculé selon la formule: durée facturable en minutes / 60 × tarif horaire conservé dans la session.
- **RG5.r:** Le montant calculé est arrondi à la coupure de `100 MGA` uniquement à la fin du calcul. L'arrondi `HALF_UP` est utilisé: une partie résiduelle inférieure à `50 MGA` est arrondie vers le bas et une partie supérieure ou égale à `50 MGA` vers le haut.

## Tarifs

- **RG6:** Pour un tarif, on connaît son montant et sa date de début.
- **RG6.a:** Un tarif est exprimé en montant par heure de connexion.
- **RG6.b:** Plusieurs tarifs peuvent être définis au cours de l'activité du cybercafé.
- **RG6.c:** La date de début d'un tarif est automatiquement définie par le système à la date et à l'heure de son enregistrement. Elle n'est pas renseignée par le manager.
- **RG6.d:** Un tarif déjà utilisé par une session ne peut pas être modifié ni supprimé.

## Paiements

- **RG7:** Pour un paiement, on connaît son montant, sa date et heure de paiement ainsi que son mode de paiement.
- **RG7.a:** Un paiement concerne exactement une seule session.
- **RG7.b:** Une session peut faire l'objet de plusieurs paiements, ou d'aucun.
- **RG7.c:** Dans la version actuelle, un paiement est effectué uniquement en espèces.
- **RG7.d:** Un paiement est enregistré par exactement un utilisateur.
- **RG7.e:** Un utilisateur peut enregistrer plusieurs paiements, ou aucun.
- **RG7.f:** La date et l'heure d'un paiement sont générées automatiquement par le système lors de son enregistrement.
- **RG7.g:** Un paiement est enregistré uniquement après confirmation effective de la réception de l'argent par l'utilisateur responsable.
- **RG7.h:** La somme des paiements effectués pour une session ne peut pas dépasser le montant payable après arrondi.
- **RG7.i:** Un paiement ne peut être enregistré que pour une session `ACTIVE`; un paiement est interdit pour une session `PENDING`, `CANCELLED`, `COMPLETED` ou `EXPIRED`.
- **RG7.j:** Une session peut être réglée en une seule fois ou en plusieurs paiements.
- **RG7.k:** Le reste à payer d'une session correspond au montant payable après arrondi moins la somme des paiements déjà effectués.
- **RG7.l:** Le statut de paiement d'une session est calculé selon le montant total des paiements enregistrés: non payé si aucun paiement n'est enregistré, partiellement payé si le reste à payer est positif, et payé si le reste à payer est nul. Ce statut n'est pas stocké dans la base de données.

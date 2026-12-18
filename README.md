# Implémentation prévue

#### Create Read Update Delete (CRUD)

### Niveau 1 :
* C Conseillers
* CRU Clients

### Niveau 2:
* CU Comptes

### Niveau 3:
* Règles métier liées aux comptes

### Niveau 4:
* Audit
* Simulation de crédits

## Ce que l'on a fait 

Nous sommes restés sur notre plan de base d'architecture en couche et sans changer de plan pour les fonctionnalités à implémenter.

#### Le schéma UML se trouve à la racine : uml.drawio

Les fonctionnalités implémentées sont : 
* CRUD Client
* CR + une partie de la déletion d'un Conseiller

les règles métiers implémentées sont :
* Un conseiller ne pas gérer plus de 10 clients au maximum -> UNAUTHORIZED "Un conseiller ne dois avoir que 10 clients max" si on tente quand même
* Un conseiller ne peut pas être supprimé si au moins un client lui est toujours attribué : CONFLICT "Cannot delete conseiller who still has assigned or archived clients" si on tente quand même

IA :
* Debug fonction de mapper à cause du lien entre Client et Conseiller
* Fix fonction add client à cause du lien entre Client et Conseiller
* Debug de paramètre maven au démarrage du projet
* Génération des commandes de test à la suite de ce fichier

---

## Commandes `curl` de test (Scénario complet)

> Prérequis : l'application tourne en local sur `http://localhost:8080` (base H2 en mémoire vide au démarrage).

### 1. Création de conseillers (`POST /conseiller`)

```bash
# Créer le conseiller #1 (recevra des clients) -> 201 Created
curl -i -X POST http://localhost:8080/conseiller

# Créer le conseiller #2 (servira au transfert de client) -> 201 Created
curl -i -X POST http://localhost:8080/conseiller

# Créer le conseiller #3 (restera sans client pour tester la suppression) -> 201 Created
curl -i -X POST http://localhost:8080/conseiller
```

### 2. Lecture des conseillers (`GET /conseiller`, `GET /conseiller/{id}`)

```bash
# Lister tous les conseillers -> 200 OK
curl -i http://localhost:8080/conseiller

# Récupérer le conseiller #1 -> 200 OK
curl -i http://localhost:8080/conseiller/1

# Tester un conseiller inexistant -> 404 Not Found
curl -i http://localhost:8080/conseiller/999
```

### 3. Création de clients et validations (`POST /clients`)

```bash
# Créer le client #1 rattaché au conseiller #1 -> 201 Created
curl -i -X POST http://localhost:8080/clients \
  -H "Content-Type: application/json" \
  -d '{
    "first_name": "Jean",
    "last_name": "Dupont",
    "address": "14bis rue Voltaire",
    "postcode": "94270",
    "city": "Le Kremlin-Bicêtre",
    "phone_number": "0102030405",
    "id_conseiller": 1
  }'

# Tester la création avec un conseiller inexistant -> 404 Not Found
curl -i -X POST http://localhost:8080/clients \
  -H "Content-Type: application/json" \
  -d '{
    "first_name": "Marie",
    "last_name": "Curie",
    "id_conseiller": 999
  }'

# Tester la validation (champs obligatoires manquants) -> 400 Bad Request
curl -i -X POST http://localhost:8080/clients \
  -H "Content-Type: application/json" \
  -d '{
    "first_name": "",
    "last_name": "Martin"
  }'
```

### 4. Lecture des clients et vérification du lien avec le conseiller (`GET /clients`)

```bash
# Lister tous les clients actifs -> 200 OK
curl -i http://localhost:8080/clients

# Récupérer le client #1 -> 200 OK
curl -i http://localhost:8080/clients/1

# Vérifier que le client #1 apparaît bien dans la liste du conseiller #1 -> 200 OK
curl -i http://localhost:8080/conseiller/1
```

### 5. Mise à jour et réaffectation d'un client (`PATCH /clients/{id}`)

```bash
# Mettre à jour les coordonnées du client #1 -> 200 OK
curl -i -X PATCH http://localhost:8080/clients/1 \
  -H "Content-Type: application/json" \
  -d '{
    "first_name": "Jean",
    "last_name": "Dupont",
    "address": "10 avenue des Champs-Élysées",
    "postcode": "75008",
    "city": "Paris",
    "phone_number": "0611223344"
  }'

# Transférer le client #1 du conseiller #1 vers le conseiller #2 -> 200 OK
curl -i -X PATCH http://localhost:8080/clients/1 \
  -H "Content-Type: application/json" \
  -d '{
    "first_name": "Jean",
    "last_name": "Dupont",
    "id_conseiller": 2
  }'

# Vérifier que le conseiller #1 n'a plus le client #1 et que le conseiller #2 l'a bien
curl -i http://localhost:8080/conseiller/1
curl -i http://localhost:8080/conseiller/2
```

### 6. Test de la règle métier : maximum 10 clients par conseiller

```bash
# Ajouter 10 clients au conseiller #1 -> 201 Created pour chacun
for i in $(seq 1 10); do
  curl -s -o /dev/null -w "Client $i -> HTTP %{http_code}\n" -X POST http://localhost:8080/clients \
    -H "Content-Type: application/json" \
    -d "{
      \"first_name\": \"Client$i\",
      \"last_name\": \"Test\",
      \"id_conseiller\": 1
    }"
done

# Tenter d'ajouter un 11e client au conseiller #1 -> 401 Unauthorized ("Un conseiller ne dois avoir que 10 clients max")
curl -i -X POST http://localhost:8080/clients \
  -H "Content-Type: application/json" \
  -d '{
    "first_name": "Client11",
    "last_name": "Trop",
    "id_conseiller": 1
  }'

# Tenter de transférer le client #1 (du conseiller #2) vers le conseiller #1 déjà plein -> 401 Unauthorized
curl -i -X PATCH http://localhost:8080/clients/1 \
  -H "Content-Type: application/json" \
  -d '{
    "first_name": "Jean",
    "last_name": "Dupont",
    "id_conseiller": 1
  }'
```

### 7. Suppression (soft-delete) d'un client (`DELETE /clients/{id}`)

```bash
# Supprimer (soft-delete) le client #1 -> 204 No Content
curl -i -X DELETE http://localhost:8080/clients/1

# Vérifier que le client #1 n'est plus accessible -> 404 Not Found
curl -i http://localhost:8080/clients/1

# Vérifier qu'il n'apparaît plus dans la liste des clients actifs du conseiller #2 -> 200 OK (clients: [])
curl -i http://localhost:8080/conseiller/2

# Tenter de supprimer une seconde fois le client #1 déjà supprimé -> 404 Not Found
curl -i -X DELETE http://localhost:8080/clients/1
```

### 8. Suppression d'un conseiller et règle métier (`DELETE /conseiller/{id}`)

```bash
# Supprimer le conseiller #3 (qui n'a aucun client) -> 204 No Content
curl -i -X DELETE http://localhost:8080/conseiller/3

# Tenter de supprimer le conseiller #1 (qui a des clients actifs) -> 409 Conflict
curl -i -X DELETE http://localhost:8080/conseiller/1

# Tenter de supprimer le conseiller #2 (qui a un client archivé / soft-deleted en base) -> 409 Conflict
curl -i -X DELETE http://localhost:8080/conseiller/2

# Tenter de supprimer un conseiller inexistant -> 404 Not Found
curl -i -X DELETE http://localhost:8080/conseiller/999
```
# Implémentation prévue

#### Create Read Update Delete (CRUD)

### Niveau 1 :
* C Conseillers
* CRU Clients

### Niveau 2:
* CU Comptes
* D Clients

### Niveau 3:
* Règles métier liées aux comptes

### Niveau 4:
* Audit
* Simulation de crédits





## Ce que l'on A fait 

Nous sommes rester sur notre plan de base d'architecture en couche et sans changer de plan pour les fonctionnalités à implémenter.

Les fonctionnalités implémentées sont : 
* CRUD Client
* CR D/2 Conseiller

les règles métiers implémentées sont :
* Un conseiller ne pas gérer plus de 10 clients au maximum -> UNAUTHORIZED "Un conseiller ne dois avoir que 10 clients max" si on tente quand même
* Un conseiller ne peut pas être supprimer si au moins un client lui est toujours attribué : CONFLICT "Cannot delete conseiller who still has assigned or archived clients" si on tente quand même

IA :
* Debug fonction de mapper a cause du lien entre Client et Conseiller
* Fix fonction add client a cause du lien entre Client et Conseiller
* Debug de paramètre maven au demarrage du projet

Notre utilisations de l'IA c'est limité au débug des fonctions de mapper à cause du lien entre client et conseiller ainsi que l'ajout du lien entre client et conseillé dans la DB
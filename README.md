# 04-event-sourcing-cqrs

# Event Sourcing et CQRS avec Spring Boot et Axon

## Description

Cette application gère des comptes bancaires.

Elle permet de :

- créer un compte
- créditer un compte (ajouter de l'argent)
- débiter un compte (retirer de l'argent)
- voir les comptes et leurs opérations
- suivre un compte en temps réel

Le cours prévoit aussi l'activation d'un compte.

## Les deux principes

### Event Sourcing

On enregistre tous les événements : compte créé, compte crédité, compte débité.
Avec ces événements, on peut retrouver l'état actuel du compte.
On garde ainsi tout l'historique, ce qui aide à vérifier et à trouver les erreurs.

### CQRS

On sépare l'application en deux parties :

- **Commandes** : pour modifier les données
- **Requêtes** : pour lire les données

Chaque partie a son propre modèle.

## Fonctionnement

```
Commande -> Agrégat -> Événement -> Event Store
                           |
                           v
                    Base de lecture <- Requête
```

## Technologies

- Java et Spring Boot
- Axon Framework
- Spring Data JPA
- MySQL (comptes) et H2 (statistiques)
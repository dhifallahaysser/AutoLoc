# Guide de l'API AutoLoc

L'application Spring Boot écoute sur `http://localhost:8085/api` selon la configuration actuelle.
La documentation Swagger est disponible sur `http://localhost:8085/api/swagger-ui/index.html`.

## Opérations CRUD

Les ressources `agence`, `client`, `contrat`, `employe`, `equipement`, `maintenance`, `paiement`, `reservation` et `vehicule` exposent les opérations CRUD :

| Méthode | URL | Description |
| --- | --- | --- |
| GET | `/{ressource}` | Lister les éléments |
| GET | `/{ressource}/{id}` | Lire un élément |
| POST | `/{ressource}` | Créer un élément |
| PUT | `/{ressource}` | Modifier un élément (ID requis dans le JSON) |
| DELETE | `/{ressource}/{id}` | Supprimer un élément |

## Fonctions véhicules

| Méthode | URL | Description |
| --- | --- | --- |
| PUT | `/vehicule/{idVehicule}/agence/{idAgence}` | Affecter une agence |
| DELETE | `/vehicule/{idVehicule}/agence` | Retirer l'agence |
| PUT | `/vehicule/{idVehicule}/equipement/{idEquipement}` | Affecter un équipement |
| DELETE | `/vehicule/{idVehicule}/equipement/{idEquipement}` | Retirer un équipement |
| POST | `/vehicule/{idAgence}` | Créer un véhicule et l'affecter à une agence |
| POST | `/vehicule/dto` | Créer un véhicule validé par DTO |
| GET | `/vehicule/categorie/{categorie}` | Filtrer par catégorie |
| GET | `/vehicule/categorie-tarif/{categorie}?min=10&max=100` | Filtrer par catégorie et tarif (bornes facultatives) |
| GET | `/vehicule/categorie-agence/{categorie}?nomAgence=Tunis` | Filtrer par catégorie et agence |

Le DTO de création requiert une immatriculation de 9 caractères. Exemple :

```json
{
  "immatriculation": "123TU4567",
  "marque": "Renault",
  "modele": "Clio",
  "categorie": "CITADINE",
  "tarifJournalier": 85.00
}
```

## Routes compatibles AutoLoc

Les routes suivantes conservent aussi les noms utilisés dans le projet de référence :

- `PUT /vehicule/{id}/assign/agence/{idAgence}` et `PUT /vehicule/{id}/assign/equipement/{idEquipement}`
- `PUT /vehicule/{id}/unassign/agence/{idAgence}` et `PUT /vehicule/{id}/unassign/equipement/{idEquipement}`
- `GET /vehicule/dto/{id}`
- `GET /vehicule/categorie_Tarif/{categorie}`
- `GET /vehicule/categorie_Agence_Nom/{categorie}?nomAgence=Tunis`
- `GET /vehicule/recherche_categorie_Agence_Nom/{categorie}?nomAgence=Tunis`

## Captures demandées

1. Démarrer MySQL et créer une agence ainsi qu'un véhicule associés.
2. Ouvrir Swagger sur `http://localhost:8085/api/swagger-ui/index.html`.
3. Exécuter `GET /vehicule/recherche_categorie_Agence_Nom/{categorie}?nomAgence=Tunis`, puis capturer la réponse JSON.
4. Lancer l'application avec `mvnw.cmd spring-boot:run` et capturer la console après 15 secondes : elle doit afficher `alert`.
5. Exécuter une requête CRUD depuis Swagger et capturer les lignes AOP `Avant`, `Après` et `Temps d'exécution` dans la console.

Les valeurs acceptées pour `categorie` et les autres énumérations sont définies dans les enums du projet.

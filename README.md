# AutoLoc

Application Spring Boot de gestion d'une agence de location de voitures : agences, véhicules, employés, équipements, clients, réservations, contrats, paiements et maintenances.

## Technologies

- Java 17, Spring Boot 4.1.1 (Web MVC, Data JPA, AspectJ)
- MySQL, Lombok

## Lancer le projet

1. Démarrer MySQL (Laragon ou XAMPP) sur le port **3306**, utilisateur `root` sans mot de passe.
   La base `autoloc` et ses tables sont créées automatiquement au démarrage (`createDatabaseIfNotExist=true`, `ddl-auto=update`).
2. Ouvrir le dossier dans IntelliJ IDEA, puis lancer `AutolocApplication`.
   En ligne de commande : `./mvnw spring-boot:run` (ou `mvnw.cmd spring-boot:run` sous Windows).
3. Ouvrir http://localhost:8086 : la page d'accueil liste les ressources.
4. Importer `AutoLoc_Postman_Collection.json` dans Postman et jouer les requêtes dans l'ordre, sur une base vide.

## Contenu

| Partie | Où |
|---|---|
| Entités JPA, enums, associations (OneToMany, ManyToOne, OneToOne, ManyToMany) | `entities/` |
| Repositories Spring Data JPA | `repositories/` |
| Services (interface + implémentation) | `services/` |
| Contrôleurs REST (CRUD + affectations) | `controllers/` |
| Tâches planifiées `@Scheduled` (fixedRate, fixedDelay, cron) | `IVehiculeServiceImp`, `IAgenceServiceImp` |
| AOP : `@Before`, `@After`, `@Around`, `@AfterThrowing` | `config/` |

## Routes

Pour chaque ressource (`agence`, `vehicule`, `employe`, `equipement`, `client`, `reservation`, `contrat`, `paiement`, `maintenance`) :

- `POST /{ressource}` ajouter
- `PUT /{ressource}` modifier
- `GET /{ressource}` lister
- `GET /{ressource}/getById/{id}` consulter
- `DELETE /{ressource}/delete/{id}` supprimer

Routes spécifiques :

- `POST /agence/ajouterAgenceEtAffecterVehicules`
- `PUT /employe/affecter/{idEmploye}/{idAgence}` et `PUT /employe/desaffecter/{idEmploye}`
- `PUT /vehicule/affecterEquipement/{idVehicule}/{idEquipement}` et `PUT /vehicule/desaffecterEquipement/{idVehicule}/{idEquipement}`

## Atelier JPQL

Requêtes écrites avec `@Query` dans les repositories, exposées par les services et les contrôleurs :

| Besoin | Méthode | Route |
|---|---|---|
| Véhicules d'une agence | `List<Vehicule> getVehiculesByAgence(Long idAgence)` | `GET /vehicule/getVehiculesByAgence/{idAgence}` |
| Réservations d'un client | `List<Reservation> getReservationsByClient(Long idClient)` | `GET /reservation/getReservationsByClient/{idClient}` |
| Nombre de véhicules par agence | `List<Object[]> countVehiculesByAgence()` → `[idAgence, nom, nombre]` | `GET /vehicule/countVehiculesByAgence` |
| Nombre de réservations par client | `List<Object[]> countReservationsByClient()` → `[idClient, nom, prenom, nombre]` | `GET /reservation/countReservationsByClient` |

Les deux comptages partent de l'agence (ou du client) avec un `LEFT JOIN`, pour afficher aussi ceux qui ont 0 véhicule (ou 0 réservation).

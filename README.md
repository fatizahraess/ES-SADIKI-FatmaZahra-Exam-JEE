🏦 Gestion des Contrats d'Assurance - Backend

[![Java](https://img.shields.io/badge/Java-17-blue.svg)](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

##  Description

API RESTful pour la gestion complète des contrats d'assurance.  
L'application permet de gérer trois types de contrats : **Automobile**, **Habitation** et **Santé**, ainsi que les clients et les paiements associés.

Projet réalisé dans le cadre de l'examen d'**Architecture Distribuée et Middleware** - ENSET Mohammedia.

## Fonctionnalités

- ✅ **Gestion des clients** (CRUD complet)
- ✅ **Gestion des contrats** (Auto, Habitation, Santé)
- ✅ **Gestion des paiements** (Mensualité, Annuel, Exceptionnel)
- ✅ **Validation et résiliation** des contrats
- ✅ **Recherche avancée** (par mot-clé, montant, expiration)
- ✅ **Documentation Swagger** générée automatiquement
- ✅ **Architecture en couches** (DAO, Service, Controller)

## Technologies utilisées

| Catégorie | Technologies |
|-----------|--------------|
| **Langage** | Java 17 |
| **Framework** | Spring Boot 3.x |
| **Base de données** | H2 (dev) / MySQL (prod) |
| **ORM** | Spring Data JPA, Hibernate |
| **Documentation API** | SpringDoc OpenAPI (Swagger) |
| **Outils** | Lombok, Maven |

## 📁 Structure du projet
src/main/java/org/example/essadiki/fatimazahra/controlebackendessadikifatimazahra/
├── config/ # Configuration (Swagger, CORS)
├── controllers/ # REST Controllers
├── dtos/ # Data Transfer Objects
├── entities/ # JPA Entities
├── enums/ # Énumérations (Statut, Type, Niveau)
├── exceptions/ # Exceptions personnalisées
├── mappers/ # DTO-Entity mappers
├── repositories/ # Spring Data JPA
├── services/ # Interfaces service
│             # Implémentations
└── Application.java # Point d'entrée

### Énumérations

| Enum | Valeurs |
|------|---------|
| `StatutContrat` | EN_COURS, VALIDE, RESILIE |
| `TypeLogement` | APPARTEMENT, MAISON, LOCAL_COMMERCIAL |
| `NiveauCouverture` | BASIQUE, INTERMEDIAIRE, PREMIUM |
| `TypePaiement` | MENSUALITE, PAIEMENT_ANNUEL, PAIEMENT_EXCEPTIONNEL |

## Installation et exécution

### Prérequis

- JDK 17+
- Maven 3.6+

### Étapes

```bash
# 1. Cloner le repository
git clone https://github.com/fatizahraess/VotreNom-VotrePrenom-Exam-JEE.git

# 2. Compiler le projet
mvn clean compile

# 3. Lancer l'application
mvn spring-boot:run

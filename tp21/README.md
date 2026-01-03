# 🚗 TP21 - Architectures Microservices avec Spring Boot & Eureka

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4.0-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-2024.0.1-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![Java](https://img.shields.io/badge/Java-17-007396?style=for-the-badge&logo=java&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&logo=mysql&logoColor=white)

## 📝 Présentation du Projet

Ce projet illustre la mise en œuvre d'une architecture microservices robuste utilisant l'écosystème **Spring Cloud**. Il s'agit d'une évolution du projet `TP21_WebClient`, restructurée pour offrir une meilleure scalabilité et une gestion centralisée de la découverte des services.

L'objectif est de gérer un système de location ou de gestion de véhicules où les clients et les voitures sont gérés par des services distincts, communiquant de manière fluide via un registre de services.

---

## 🏗️ Architecture du Système

Le projet est décomposé en trois composants principaux :

1.  **🔍 Eureka Server (`eureka-server`)** : Le cœur du système. Il agit comme un annuaire où chaque microservice s'enregistre au démarrage, permettant une communication dynamique sans adresses IP statiques.
2.  **🚘 Service Car (`service-car`)** : Microservice dédié à la gestion du catalogue de véhicules.
3.  **👥 Service Client (`service-client`)** : Microservice gérant les informations et les interactions des clients.

---

## 🛠️ Stack Technique

- **Framework Principal** : [Spring Boot 3.4.0](https://spring.io/projects/spring-boot)
- **Découverte de Services** : [Spring Cloud Netflix Eureka](https://spring.io/projects/spring-cloud-netflix)
- **Accès aux Données** : Spring Data JPA / Hibernate
- **Communication Inter-Service** : Spring WebFlux (WebClient) & LoadBalancer
- **Base de Données** : MySQL
- **Gestionnaire de Dépendances** : Maven

---

## 🚀 Guide de Démarrage Rapide

### 1. Prérequis
- Java 17 ou supérieur.
- MySQL Server installé et en cours d'exécution.
- Maven (ou utiliser le wrapper `./mvnw` fourni).

### 2. Configuration de la Base de Données
Créez les bases de données nécessaires dans votre instance MySQL :
```sql
CREATE DATABASE carservicedb;
CREATE DATABASE clientservicedb;
```

### 3. Ordre de Lancement

> **Important** : Le serveur Eureka doit toujours être démarré en premier.

#### **Étape A : Serveur Eureka**
```bash
cd tp21/eureka-server
./mvnw spring-boot:run
```
Accédez au tableau de bord Eureka sur : [http://localhost:8761](http://localhost:8761)

#### **Étape B : Microservices**
Ouvrez deux nouveaux terminaux :
```bash
# Terminal 1 : Service Client
cd tp21/service-client
./mvnw spring-boot:run

# Terminal 2 : Service Car
cd tp21/service-car
./mvnw spring-boot:run
```

---

## 📊 Endpoints Principaux

| Service | Port | Description |
| :--- | :--- | :--- |
| `Eureka Server` | `8761` | Dashboard de monitoring des services |
| `Service Client` | `8081` | API de gestion des clients |
| `Service Car` | `8082` | API de gestion des voitures |

---

## ⚙️ Configuration

Chaque microservice est configurable via son fichier `src/main/resources/application.yaml`. Vous pouvez y modifier :
- Le port d'écoute.
- Les identifiants de connexion MySQL.
- Le nom de l'application enregistré dans Eureka.

---

## 👨‍💻 Auteur

Développé et maintenu dans le cadre du cursus de formation au architectures distribuées.

---
*© 2026 - Modern Microservices Architecture*

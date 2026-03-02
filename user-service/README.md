# User Service - Architecture Microservices

## 🎯 Rôle du Service
Service central de gestion des utilisateurs et d'authentification pour la clinique.

## 📦 Fonctionnalités

### ✅ Authentification
- Login avec JWT
- Génération et validation de tokens
- Durée de session : 24h

### ✅ Gestion des Utilisateurs
- **Patients** : Informations médicales, antécédents, allergies
- **Médecins** : Spécialités, relation avec secrétaires
- **Secrétaires** : Gestion administrative
- **Administrateurs** : Contrôle total

## 🗄️ Base de Données
- **Nom** : `user_db`
- **Type** : PostgreSQL
- **Port** : 5432

## 🔌 API Endpoints

### Authentification
- `POST /auth/login` - Connexion utilisateur

### Patients
- `POST /patients` - Créer un patient
- `GET /patients` - Liste tous les patients
- `GET /patients/{id}` - Détails d'un patient
- `PUT /patients/{id}` - Modifier un patient
- `DELETE /patients/{id}` - Supprimer un patient

### Médecins, Secrétaires, Administrateurs
(À implémenter de manière similaire)

## 🔐 Sécurité
- Spring Security avec BCrypt
- JWT avec clé secrète Base64
- CORS configuré pour le frontend
- Autorisation par rôles (@PreAuthorize)

## 🚀 Démarrage

### Prérequis
1. Créer la base de données :
```sql
CREATE DATABASE user_db;
```

2. Configurer `application.yml` :
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/user_db
    username: postgres
    password: 12345678
```

3. Démarrer le service :
```bash
cd user-service
mvn spring-boot:run
```

## 📡 Enregistrement Eureka
- Service Name: `user-service`
- Port: 8081
- Eureka URL: http://localhost:8761

## 🔗 Communication
- Accessible via API Gateway sur le port 8080
- Routes : `/api/auth/**`, `/api/patients/**`, `/api/medecins/**`, etc.

## ✅ Compatibilité Frontend
Toutes les structures de données (DTOs, entités, enums) sont identiques au backend monolithe pour assurer la compatibilité avec le frontend Angular existant.

# Guide de Migration vers Architecture Microservices - Clinique Management

## 📊 Analyse du Backend Actuel

### Fonctionnalités Identifiées :

**1. Gestion des Utilisateurs**
- Authentification JWT
- Gestion des rôles (ADMIN, MEDECIN, SECRETAIRE, PATIENT)
- CRUD Patients, Médecins, Secrétaires, Administrateurs

**2. Gestion des Rendez-vous**
- Planification et gestion des rendez-vous
- Types de rendez-vous
- Statuts des rendez-vous

**3. Gestion Financière**
- Facturation avec lignes de facture
- Gestion des paiements
- Statistiques de revenus
- Génération PDF des factures

**4. Gestion Médicale**
- Prescriptions avec lignes de prescription
- Antécédents et allergies des patients

**5. Communication**
- Messagerie WebSocket temps réel
- Notifications
- Envoi d'emails

## 🏗️ Architecture Microservices Proposée

### Microservices à Créer :

1. **User Management Service** (Port 8081)
2. **Appointment Service** (Port 8082)
3. **Billing Service** (Port 8083)
4. **Medical Records Service** (Port 8084)
5. **Notification Service** (Port 8085)
6. **API Gateway** (Port 8080)
7. **Service Discovery** (Port 8761)

## 🚀 Guide de Création Étape par Étape

### Étape 1: Configuration de l'Infrastructure

#### 1.1 Créer le Service Discovery (Eureka Server)

```bash
mkdir clinique-microservices
cd clinique-microservices
mkdir eureka-server
cd eureka-server
```

**pom.xml**
```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0">
    <modelVersion>4.0.0</modelVersion>
    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.4.5</version>
    </parent>
    <groupId>com.clinique</groupId>
    <artifactId>eureka-server</artifactId>
    <version>1.0.0</version>
    
    <dependencies>
        <dependency>
            <groupId>org.springframework.cloud</groupId>
            <artifactId>spring-cloud-starter-netflix-eureka-server</artifactId>
        </dependency>
    </dependencies>
    
    <dependencyManagement>
        <dependencies>
            <dependency>
                <groupId>org.springframework.cloud</groupId>
                <artifactId>spring-cloud-dependencies</artifactId>
                <version>2023.0.6</version>
                <type>pom</type>
                <scope>import</scope>
            </dependency>
        </dependencies>
    </dependencyManagement>
</project>
```

**Application.java**
```java
@SpringBootApplication
@EnableEurekaServer
public class EurekaServerApplication {
    public static void main(String[] args) {
        SpringApplication.run(EurekaServerApplication.class, args);
    }
}
```

**application.yml**
```yaml
server:
  port: 8761
eureka:
  client:
    register-with-eureka: false
    fetch-registry: false
```

#### 1.2 Créer l'API Gateway

```bash
cd ..
mkdir api-gateway
cd api-gateway
```

**pom.xml**
```xml
<dependencies>
    <dependency>
        <groupId>org.springframework.cloud</groupId>
        <artifactId>spring-cloud-starter-gateway</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.cloud</groupId>
        <artifactId>spring-cloud-starter-netflix-eureka-client</artifactId>
    </dependency>
    <dependency>
        <groupId>io.jsonwebtoken</groupId>
        <artifactId>jjwt-api</artifactId>
        <version>0.12.6</version>
    </dependency>
</dependencies>
```

**application.yml**
```yaml
server:
  port: 8080
spring:
  application:
    name: api-gateway
  cloud:
    gateway:
      routes:
        - id: user-service
          uri: lb://user-service
          predicates:
            - Path=/api/auth/**, /api/users/**, /api/patients/**, /api/medecins/**
        - id: appointment-service
          uri: lb://appointment-service
          predicates:
            - Path=/api/rendezvous/**
        - id: billing-service
          uri: lb://billing-service
          predicates:
            - Path=/api/factures/**, /api/revenus/**
eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka
```

### Étape 2: Créer le User Management Service

```bash
cd ..
mkdir user-service
cd user-service
```

**pom.xml**
```xml
<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-security</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.cloud</groupId>
        <artifactId>spring-cloud-starter-netflix-eureka-client</artifactId>
    </dependency>
    <dependency>
        <groupId>org.postgresql</groupId>
        <artifactId>postgresql</artifactId>
    </dependency>
    <dependency>
        <groupId>io.jsonwebtoken</groupId>
        <artifactId>jjwt-api</artifactId>
        <version>0.12.6</version>
    </dependency>
</dependencies>
```

**Structure des entités (extraites de votre code actuel)**
```java
// Utilisateur.java - classe abstraite de base
// Patient.java - entité patient
// Medecin.java - entité médecin héritant d'Utilisateur
// Secretaire.java - entité secrétaire
// Administrateur.java - entité admin
```

**application.yml**
```yaml
server:
  port: 8081
spring:
  application:
    name: user-service
  datasource:
    url: jdbc:postgresql://localhost:5432/user_db
    username: postgres
    password: 12345678
  jpa:
    hibernate:
      ddl-auto: update
eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka
```

### Étape 3: Créer l'Appointment Service

```bash
cd ..
mkdir appointment-service
cd appointment-service
```

**Entités principales**
```java
// RendezVous.java
// TypeRendezVous.java
```

**Communication inter-services**
```java
@Component
public class UserServiceClient {
    @Autowired
    private RestTemplate restTemplate;
    
    public PatientDTO getPatient(Long patientId) {
        return restTemplate.getForObject(
            "http://user-service/api/patients/" + patientId, 
            PatientDTO.class
        );
    }
}
```

### Étape 4: Créer le Billing Service

```bash
cd ..
mkdir billing-service
cd billing-service
```

**Entités principales**
```java
// Facture.java
// LigneFacture.java
```

**Service de génération PDF**
```java
@Service
public class PdfService {
    // Logique de génération PDF avec iText
}
```

### Étape 5: Créer le Medical Records Service

```bash
cd ..
mkdir medical-service
cd medical-service
```

**Entités principales**
```java
// Prescription.java
// LignePrescription.java
```

### Étape 6: Créer le Notification Service

```bash
cd ..
mkdir notification-service
cd notification-service
```

**Fonctionnalités**
- WebSocket pour messagerie temps réel
- Envoi d'emails
- Notifications push

## 🔧 Configuration Commune

### Base de données par service
- **user-service**: `user_db`
- **appointment-service**: `appointment_db`
- **billing-service**: `billing_db`
- **medical-service**: `medical_db`
- **notification-service**: `notification_db`

### Configuration Docker Compose

```yaml
version: '3.8'
services:
  postgres-user:
    image: postgres:15
    environment:
      POSTGRES_DB: user_db
      POSTGRES_USER: postgres
      POSTGRES_PASSWORD: 12345678
    ports:
      - "5432:5432"
  
  postgres-appointment:
    image: postgres:15
    environment:
      POSTGRES_DB: appointment_db
      POSTGRES_USER: postgres
      POSTGRES_PASSWORD: 12345678
    ports:
      - "5433:5432"
  
  eureka-server:
    build: ./eureka-server
    ports:
      - "8761:8761"
  
  api-gateway:
    build: ./api-gateway
    ports:
      - "8080:8080"
    depends_on:
      - eureka-server
  
  user-service:
    build: ./user-service
    ports:
      - "8081:8081"
    depends_on:
      - postgres-user
      - eureka-server
```

## 📋 Plan de Migration

### Phase 1: Infrastructure (Semaine 1)
1. Configurer Eureka Server
2. Configurer API Gateway
3. Configurer bases de données

### Phase 2: Services Core (Semaine 2-3)
1. Migrer User Management Service
2. Migrer Appointment Service
3. Tester communication inter-services

### Phase 3: Services Métier (Semaine 4-5)
1. Migrer Billing Service
2. Migrer Medical Records Service
3. Migrer Notification Service

### Phase 4: Tests et Déploiement (Semaine 6)
1. Tests d'intégration
2. Tests de charge
3. Déploiement production

## 🔐 Sécurité

### JWT partagé entre services
```java
@Component
public class JwtUtil {
    // Logique JWT commune à tous les services
}
```

### Configuration CORS dans Gateway
```java
@Bean
public CorsWebFilter corsWebFilter() {
    // Configuration CORS
}
```

## 📝 Notes Importantes

- Chaque service doit avoir sa propre base de données
- Utiliser des DTOs pour la communication inter-services
- Implémenter des circuit breakers pour la résilience
- Configurer des logs centralisés
- Mettre en place des health checks

Ce guide vous permettra de migrer progressivement votre monolithe vers une architecture microservices tout en conservant toutes les fonctionnalités existantes.
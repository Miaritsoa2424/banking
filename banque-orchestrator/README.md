# 🏦 Banque Orchestrator - Spring MVC

Application orchestratrice Spring MVC pour la gestion des comptes bancaires.

## 🚀 Fonctionnalités

- ✅ Interface web moderne
- ✅ Appels EJB distants vers le service banque-compte
- ✅ Gestion des comptes bancaires
- ✅ Consultation de soldes
- ✅ Opérations de retrait

## 🛠️ Technologies

- **Spring MVC 5.3**
- **JSP + JSTL**
- **WildFly EJB Client**
- **Maven**
- **Java 11**

## 📦 Déploiement

```bash
# Construction
mvn clean package

# Déploiement sur WildFly
mvn wildfly:deploy
```

## 🌐 Accès

- **URL**: http://localhost:8080/banque-orchestrator/

## 📋 Prérequis

- WildFly 26+ en cours d'exécution
- Application `banque-compte` déployée
- Java 11+

## 🏗️ Structure

```
banque-orchestrator/
├── src/main/java/com/banque/orchestrator/
│   ├── config/          # Configuration Spring
│   ├── controller/      # Contrôleurs MVC
│   ├── service/         # Services métier
│   └── dto/            # Objets de transfert
├── src/main/webapp/
│   ├── WEB-INF/views/   # Vues JSP
│   ├── css/            # Styles
│   └── js/             # Scripts
└── pom.xml             # Configuration Maven
```

# Spring Learning Repository - Master 1 SI & IA

Ce dépôt regroupe les projets réalisés pendant le module académique Spring du Master 1 Systèmes d’Information et IA à ESISA.

L’objectif du module était d’étudier Spring en profondeur, de Spring Core (XML et annotations) jusqu’à Spring MVC et Spring Boot (JSP, Thymeleaf, REST).

Période académique: `2025`.

## Aperçu rapide

- Parcours progressif sur plusieurs approches Spring.
- Projets réels réalisés en cours, sans artifices de démonstration.
- Dépôt structuré pour une lecture professionnelle sur GitHub.

## Ce que ce dépôt démontre

- IoC et injection de dépendances.
- Configuration Spring en XML, en annotations et en Java.
- Architecture en couches: Controller -> Service -> DAO -> Model.
- Spring MVC avec JSP et Thymeleaf.
- Exposition d’endpoints REST avec `@RestController` et `@GetMapping`.
- Paramétrage applicatif via `application.properties`.
- Passage progressif vers Spring Boot et son auto-configuration.

## Parcours pédagogique

| Projet | Thème | Concepts pratiques |
|---|---|---|
| `p01-spring-desktop-xml` | Spring Core en mode XML | IoC, DI, `ClassPathXmlApplicationContext`, `beans.xml` |
| `p02-spring-desktop-annotation` | Spring Core en mode annotations | `@Configuration`, `@Bean`, `@Service`, `@Repository`, `@Autowired` |
| `p03-spring-web-xml` | Spring MVC web avec config XML | `DispatcherServlet`, `web.xml`, `controller-servlet.xml`, JSP |
| `p04-spring-web-annotations` | Spring MVC web avec config Java | Initialisation programmatique, `AnnotationConfigWebApplicationContext`, mapping MVC |
| `p05-spring-boot-jsp` | Introduction Spring Boot + JSP | Auto-configuration Boot, controller MVC, vue JSP, endpoint REST simple |
| `p06-spring-boot-biblio` | Spring Boot MVC + REST | Séparation Controller/Service/DAO, endpoint REST `/api/authors`, vues JSP |
| `p07-spring-boot-jsp-thymeleaf1` | Spring Boot + Thymeleaf | Templates Thymeleaf, binding `Model`, usage de `application.properties` et beans |

## Compétences Spring démontrées

- IoC et injection de dépendances.
- Configuration Spring en XML et en Java/annotations.
- Architecture en couches: Controller -> Service -> DAO -> Model.
- Spring MVC avec JSP et Thymeleaf.
- Exposition d’endpoints REST (`@RestController`, `@GetMapping`).
- Paramétrage applicatif via `application.properties`.
- Structuration de projets Java web classiques et projets Spring Boot.

## Stack technique

- Java
- Spring Framework
- Spring MVC
- Spring Boot
- JSP
- Thymeleaf
- Maven, avec Maven Wrapper sur les projets Boot

## English Summary

This repository gathers the Spring projects completed during my Master 1 Information Systems & AI academic module (`2025`).

It showcases a progressive learning path from Spring Core (XML and annotations) to Spring MVC and Spring Boot, including JSP, Thymeleaf, and REST endpoints.

Main technical highlights:

- Dependency Injection and IoC container usage.
- Layered architecture: Controller -> Service -> DAO -> Model.
- Spring MVC with JSP and Thymeleaf views.
- REST endpoint development with `@RestController` and `@GetMapping`.
- Spring Boot application setup and configuration management.

## Endpoints visibles

- Liste auteurs (MVC): `GET /authors-list`
- API auteurs (REST): `GET /api/authors`

Note: certains projets Spring Boot utilisent un `context-path` (`/biblio`) dans `application.properties`.

## Prérequis

- JDK installé
- Maven installé, ou usage du wrapper `mvnw` pour les projets Boot
- Serveur servlet de type Tomcat/tc Server pour les projets web classiques (`p03`, `p04`)

## Lancer les projets

### 1) Projets Spring Boot (`p05`, `p06`, `p07`)

Depuis le dossier du projet:

```bash
./mvnw spring-boot:run
```

Sous Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

### 2) Projets Spring Framework classiques (`p01` à `p04`)

Ces projets ont été réalisés en contexte cours (STS/Eclipse + serveur servlet).
L’exécution se fait principalement:

- soit via la classe `EntryPoint` (projets desktop `p01`, `p02`),
- soit via déploiement web sur serveur servlet (projets web `p03`, `p04`).

## Auteur

Projet réalisé dans le cadre du Master 1 Systèmes d’Information et IA (`2025`).
Usage: portfolio technique professionnel.

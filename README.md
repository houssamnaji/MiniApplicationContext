# Mini Spring-like ApplicationContext

Ce projet est une implémentation simplifiée d'un **framework de type Spring**, permettant de :
- Charger des beans à partir d'une configuration XML (`XMLApplicationContext`).
- Charger des beans à partir d'annotations (`AnnotationConfigApplicationContext`).
- Créer un conteneur d'injection de dépendances léger.

## Structure du projet
- `org.mql.java.annotations` : Définitions des annotations (`@Bean`, `@Data`, `@StringValue`, etc.).
- `org.mql.java.application` : Cœur du framework (contextes d'application et loaders).
- `org.mql.java.models` : Classes modèles utilisées comme exemples (`Product`, `Customer`, `Invoice`).
- `org.mql.java.examples` : Exemples d'utilisation du framework.

## Exécution d'un exemple
1. Compiler le projet dans Eclipse/IntelliJ ou avec `javac`.
2. Lancer une classe du package `org.mql.java.examples`.
3. Observer l'instanciation et l'injection automatique des beans.

## Auteur
Projet académique - Mini framework inspiré de Spring.

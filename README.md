#  Mini-Projet JavaFX + JDBC — Gestion Académique

##  Présentation
Ce projet est une application desktop développée en **JavaFX** avec **JDBC pur**, permettant la gestion académique des **filières**, **étudiants**, **cours** et **dossiers administratifs**.

L’objectif est de mettre en pratique :
- JavaFX multi-vues
- JDBC sans framework ORM
- Les relations 1–N, 1–1 et N–N
- Les règles métier imposées

---
##  Captures d’écran
Les captures sont disponibles dans le dossier `screenshots`.
---

##  Base de données
Le script SQL est disponible dans le dossier `database`.

---

##  Architecture du projet

Le projet suit une architecture claire de type **MVC** 

 Cette séparation permet :
- une meilleure lisibilité
- une maintenance facile
- un respect des bonnes pratiques Java

---

##  Modèle de données

### Entités principales
- **Filiere** (id, code, nom, description)
- **Eleve** (id, matricule, nom, prénom, email, statut, filiere_id)
- **Cours** (id, code, intitulé)
- **DossierAdministratif** (relation 1–1 avec Eleve)

### Relations
- Filière → Étudiants : **1–N**
- Élève → Dossier administratif : **1–1**
- Élève ↔ Cours : **N–N**
- Filière ↔ Cours : **N–N**

Les relations sont gérées via des **clés étrangères** et des **tables d’association**.

---

## ⚙️ Choix techniques

- **JavaFX** : pour l’interface graphique multi-fenêtres
- **FXML** : séparation interface / logique
- **JDBC pur (PreparedStatement)** :
    - sécurité (contre injection SQL)
    - maîtrise totale des requêtes
- **MySQL** : base de données relationnelle
- **Maven** :
    - gestion des dépendances
    - JavaFX Maven Plugin
- **ENUM Java** pour le statut de l’élève (ACTIF / SUSPENDU)

 Aucun framework ORM (Hibernate, JPA) n’a été utilisé, conformément aux contraintes.

---

##  Règles métier implémentées

- Matricule étudiant **unique**
- Code filière / cours **unique**
- Un étudiant appartient à **une seule filière**
- Un dossier administratif est **unique par étudiant**
- Inscription aux cours gérée de manière **transactionnelle**
- Un étudiant **suspendu** ne peut pas être inscrit à un cours

---

## 🖥 Fonctionnalités réalisées

- CRUD complet des **filières**
- CRUD des **cours**
- Ajout et affichage des **étudiants**
- Sélection dynamique de la filière lors de l’ajout d’un étudiant
- Interface JavaFX avec fenêtres dédiées par module
- Chargement dynamique des vues via le menu principal

---

##  Difficultés rencontrées

- Configuration de **JavaFX avec Maven** (runtime manquant au début)
- Gestion correcte du **module-info.java**
- Problèmes de chargement des fichiers FXML (chemins absolus)
- Synchronisation entre **FXML ↔ Controller**
- Gestion des ENUM Java avec la base de données
- Respect strict de l’architecture imposée

Ces difficultés ont permis de mieux comprendre :
- le cycle de vie JavaFX
- la structure d’un projet Maven
- la liaison UI ↔ logique métier ↔ base de données

---

##  Lancement du projet

1. Importer le projet dans IntelliJ IDEA
2. Vérifier la base de données MySQL
3. Configurer les identifiants JDBC
4. Lancer la classe :


---

##  Auteur
**Anass Ait Lahcen**  
Projet académique – JavaFX & JDBC

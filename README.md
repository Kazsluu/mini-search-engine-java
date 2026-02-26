# Mini Search Engine – Java

## Description

Mini Search Engine est un moteur de recherche simplifié développé en Java.
Il permet d’indexer automatiquement un dossier de documents texte, puis d’effectuer des recherches par mots-clés avec un classement des résultats basé sur un score `TF-IDF`.

Ce projet a été réalisé afin d’approfondir les notions suivantes :
- Structures de données avancées (Map imbriquées, index inversé)
- Algorithmes de recherche et classement
- Architecture logicielle et séparation des responsabilités
- Manipulation des fichiers en Java (NIO)
- Conception orientée objet

---

## Architecture du projet

Le projet est structuré en packages :

`io.github.kaszluu.model`
→ `Document` (représentation d’un document)

`io.github.kaszluu.text`
→ `Tokenizer` (normalisation et découpage du texte)

`io.github.kaszluu.index`
→ `InvertedIndex` (structure principale d’indexation)

`io.github.kaszluu.search`
→ `SearchEngine` (orchestration : indexation + recherche)

`io.github.kaszluu.cli`
→ Interface en ligne de commande (CLI)

---

## Structure de données principale

Le cœur du moteur repose sur un index inversé :

`Map<String, Map<Integer, Integer>>`

- `String` → terme
- `Integer` (clé interne) → identifiant du document
- `Integer` (valeur interne) → fréquence du terme (TF)

Ce choix permet :
- Accès rapide aux documents contenant un terme
- Calcul efficace du `TF`, `DF` et `IDF`
- Extension possible vers des optimisations futures

---

## Fonctionnalités

- Indexation automatique d’un dossier de fichiers texte
- Tokenization avec :
  - normalisation en minuscules
  - suppression de la ponctuation
  - suppression de stopwords
- Calcul :
  - `TF` (Term Frequency)
  - `DF` (Document Frequency)
  - `IDF` (Inverse Document Frequency)
- Scoring `TF-IDF`
- Classement des résultats (Top-K)
- Interface CLI interactive

---

## Pipeline de traitement

### Indexation

1. Lecture du fichier
2. Tokenization
3. Suppression des stopwords
4. Indexation dans l’index inversé

### Recherche

1. Tokenization de la requête
2. Calcul du score `TF-IDF` pour chaque document
3. Tri décroissant des scores
4. Retour des K meilleurs documents

---

## Complexité

Soit :
- N = nombre de documents
- T = nombre total de termes
- D = nombre de documents contenant un terme
- M = nombre de documents correspondant à la requête


| Opération | Complexité |
|------------|------------|
| Indexation d’un document | O(T) |
| Calcul DF | O(1) |
| Calcul IDF | O(1) |
| Score d’une requête | O(D) |
| Top-K (tri complet) | O(M log M) |


---

## Compilation et exécution

Compilation :

`mvn clean package`

Exécution :

`mvn exec:java`

---

## Exemple d’utilisation

```console
Search => java  
[doc1.txt, doc2.txt]

Search => nonexistent  
[]

Search => exit
```
---

## Ce que j’ai appris

- Implémentation d’un index inversé
- Compréhension pratique du modèle `TF-IDF`
- Séparation claire des responsabilités (Single Responsibility Principle)
- Manipulation des Streams et API NIO en Java
- Conception d’une architecture modulaire

---

## Améliorations possibles

- Implémentation d’un algorithme de stemming (Porter Stemmer)
- Recherche approximative (distance de Levenshtein)
- Optimisation du Top-K via heap (PriorityQueue)
- Persistance de l’index sur disque
- Support de formats supplémentaires (PDF, HTML)
- Tests unitaires (JUnit)
- Interface graphique ou API REST
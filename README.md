# Concevoir avant de coder : programmation orientée objet et UML

[![Publish Slides](https://github.com/Coda-Dijon/poo-uml-m1/actions/workflows/slides.yml/badge.svg)](https://github.com/Coda-Dijon/poo-uml-m1/actions/workflows/slides.yml)
[![Licence : CC BY-SA 4.0](https://img.shields.io/badge/Licence-CC%20BY--SA%204.0-lightgrey.svg)](https://creativecommons.org/licenses/by-sa/4.0/deed.fr)

Cours de **Coda Dijon**, Master Architecture et Développement Logiciel Durable, **M1**. 2 jours (14 h).

## Objectifs pédagogiques

- Expliquer le rôle de la `modélisation` dans la conception logicielle et positionner `UML` comme un langage de communication entre développeurs plutôt que comme une spécification exhaustive
- Mobiliser les concepts fondamentaux de l'`orienté objet` (encapsulation, abstraction, polymorphisme, composition vs héritage) pour structurer un modèle
- Concevoir un `diagramme de classes` à partir d'un besoin métier en identifiant les responsabilités, les associations, les multiplicités et les dépendances
- Utiliser le `diagramme de séquence` comme outil de conception pour faire émerger les collaborations et les interfaces avant l'implémentation, et pour expliquer un flux existant
- Évaluer et faire évoluer un modèle à l'aide des principes `SOLID` et des `design patterns` usuels
- Faire le lien entre `modèle et code` : traduire un diagramme en implémentation et reconstruire un diagramme à partir d'un code existant pour en analyser le design

## Déroulé

Chaque partie suit les **4C** de Sharon Bowman (*Training From the Back of the Room*) : Connexion, Concepts, Pratique concrète, Conclusion. La pratique occupe la moitié du temps.

| Jour | # | Partie | Pratique | Durée |
| --- | --- | --- | --- | --- |
| 1 | 1 | Modéliser pour communiquer | Le téléphone arabe du modèle | 45 min |
| 1 | 2 | Les piliers objet | [ChronoTours](exercices/02-chronotours/README.md) | 1h45 |
| 1 | 3 | Le diagramme de classes | [Le Bureau des Objets Perdus du Multivers](exercices/03-objets-perdus/README.md) | 2h |
| 1 | 4 | Le diagramme de séquence | [ChronoTours hexagonal](https://github.com/Coda-Dijon/modelisation-poo/tree/correction/01-chronotours/java) | 1h45 |
| 2 | 5 | SOLID et design patterns | [Space Taxi](exercices/05-space-taxi/README.md) | 2h |
| 2 | 6 | Du modèle au code, et retour | [Dragon Pension](exercices/06-dragon-pension/README.md), ChronoTours hexagonal | 1h45 |
| 2 | 7 | **Évaluation** | [CinéCoda](exercices/07-cinecoda/README.md) | 4h |

## Organisation du dépôt

```
slides/                     # le support de cours, avec Slidev
  slides.md                 # frontmatter global et couverture
  slides/0X-*.md            # une partie par fichier
  theme/                    # thème Signal aux couleurs Coda
  setup/mermaid.ts          # rendu des diagrammes Mermaid
exercices/
  02-chronotours/           # énoncé + projet Maven de départ + test d'approbation
  03-objets-perdus/         # énoncé + projet Maven de départ + test d'approbation
  05-space-taxi/            # énoncé + code legacy + test d'approbation (vert)
  06-dragon-pension/        # énoncé + projet Maven vide
  07-cinecoda/              # énoncé, barème + projet Maven de départ (évaluation)
```

ChronoTours et CinéCoda viennent du dépôt [modelisation-poo](https://github.com/Coda-Dijon/modelisation-poo). Leurs énoncés et starters sont recopiés ici ; le corrigé de ChronoTours et sa version hexagonale (parties 4 et 6) sont sur la [branche `correction`](https://github.com/Coda-Dijon/modelisation-poo/tree/correction/01-chronotours).

## Lancer les slides

```bash
cd slides
npm install
npm run dev     # http://localhost:3030
npm run build   # build statique dans dist/
npm run export  # export en PDF
```

En ligne : **https://coda-dijon.github.io/poo-uml-m1/** (publiées à chaque push sur `main`).

## Lancer un exercice

Java 25 ou plus et Maven :

```bash
cd exercices/03-objets-perdus/java
mvn test
```

Le test d'acceptance exécute `Main` et compare sa sortie au fichier `*.approved.txt`. Rouge au départ pour ChronoTours, les Objets Perdus et CinéCoda, vert au départ pour Space Taxi (c'est le filet de sécurité du refactoring).

## Licence

Ce contenu est mis à disposition selon les termes de la licence [Creative Commons Attribution - Partage dans les mêmes conditions 4.0 International (CC BY-SA 4.0)](https://creativecommons.org/licenses/by-sa/4.0/deed.fr).

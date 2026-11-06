# Space Taxi

> **Langage :** Java (sans framework)
>
> **Durée :** 1h05, en binôme
>
> **Objectif :** évaluer un modèle existant avec SOLID, concevoir un modèle cible avec quelques design patterns, puis refactorer un axe sans rien casser.

## 1. Le contexte

**Space Taxi** est la centrale de réservation de taxis spatiaux. On y réserve une **navette**, un **téléporteur**, un **hyperwagon** ou un **cargo** pour aller d'une planète à l'autre.

Le code a été écrit vite, il y a longtemps, par quelqu'un qui est parti. Il marche. Personne n'ose y toucher.

Or le métier a des projets :

- un nouveau véhicule, la **capsule quantique**, avec un tarif dégressif ;
- remplacer la **Banque Galactique** par un nouveau prestataire de paiement ;
- envoyer les confirmations par **télépathie** en plus des hologrammes.

Avant de se lancer, l'équipe veut savoir **ce que coûte** le code actuel, et **comment le faire évoluer**.

## 2. Le code

| Fichier | Rôle |
| --- | --- |
| `RideService` | Réserve, démarre, termine, annule les courses ; calcule le chiffre d'affaires |
| `Ride` | Une course |
| `Vehicle`, `Taxi`, `Shuttle`, `Teleporter`, `HyperWagon`, `CargoShip` | Les véhicules |
| `StarMap` | Les distances entre planètes, en années-lumière |
| `GalacticBankClient` | Le client fourni par la Banque Galactique. **Vous ne pouvez pas le modifier.** |
| `HoloNotifier` | L'envoi des hologrammes |
| `Main` | Un scénario de démonstration |

Les tarifs actuels :

| Véhicule | Places | Prix |
| --- | --- | --- |
| Navette | 4 | 12 + 3 crédits par année-lumière |
| Téléporteur | 1 | 80 crédits fixes |
| Hyperwagon | 12 | 25 + 1,5 crédit par année-lumière |
| Cargo | aucune | 200 crédits fixes |

### Le filet de sécurité

`java/src/test/java/spacetaxi/AcceptanceTest.java` exécute `Main` et compare **toute** sa sortie (y compris les messages de la banque et les hologrammes) au fichier `AcceptanceTest.scenario_de_demonstration.approved.txt`. Il est **vert** au départ.

```bash
cd java
mvn test
```

Il doit **rester vert** pendant tout le refactoring. Lancez-le après chaque petit pas. Vous pouvez modifier `Main` pour l'adapter à la nouvelle API, mais pas le fichier `.approved.txt`.

## 3. Ce qui vous est demandé

| Étape | Durée | Livrable |
| --- | --- | --- |
| 1. Rétro-modéliser le code en diagramme de classes | 15 min | `AVANT.md` en Mermaid |
| 2. Auditer le code avec SOLID (grille ci-dessous) | 15 min | La grille remplie, dans `AUDIT.md` |
| 3. Dessiner le modèle cible avec **au plus 2 patterns**, justifiés | 15 min | `APRES.md` en Mermaid |
| 4. Refactorer **un seul axe**, sous le test d'approbation | 20 min | Test toujours vert, micro-commits |

### 3.1 La grille d'audit

Pour chaque principe, trouvez **une** violation et sa **preuve** dans le code (fichier, méthode, ligne).

| | Où dans le code ? | Ce que ça empêche | Coût si on ne fait rien |
| --- | --- | --- | --- |
| **S** · Single Responsibility | | | |
| **O** · Open / Closed | | | |
| **L** · Liskov Substitution | | | |
| **I** · Interface Segregation | | | |
| **D** · Dependency Inversion | | | |

Ne corrigez rien à cette étape. Une violation qu'on ne paie jamais n'est **pas** une priorité : reliez chaque ligne aux projets du métier (section 1).

### 3.2 Les patterns à votre disposition

| Pattern | La tension qu'il résout |
| --- | --- |
| **Strategy** | Une règle varie selon le cas, et on veut pouvoir en ajouter |
| **Factory** | La création d'un objet dépend d'une donnée, et elle est dupliquée |
| **Adapter** | Une API externe ne parle pas notre langage, et on ne veut pas qu'elle contamine le métier |

Pour chaque pattern retenu : quelle tension, quel projet du métier il rend possible, ce qu'il coûte.

### 3.3 Choisir l'axe à refactorer

Prenez **un** axe, celui qui débloque le projet du métier qui vous semble le plus urgent. Par exemple :

- les tarifs (Strategy) ;
- la création des véhicules (Factory) ;
- la banque (Adapter) ;
- le statut de la course, aujourd'hui une `String` publique ;
- l'interface `Vehicle` et le `CargoShip`.

## 4. Pour ceux qui finissent en avance

1. Ajoutez la **capsule quantique** : 2 places, 50 crédits pour les 10 premières années-lumière, puis 1 crédit par année-lumière. Combien de classes existantes avez-vous modifiées ?
2. Écrivez un test unitaire de `RideService` qui n'affiche rien et ne débite aucune banque. Qu'avez-vous dû changer pour y arriver ?

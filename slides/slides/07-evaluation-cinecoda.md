---
layout: section
number: 7
part: Évaluation CinéCoda
---

# Évaluation : CinéCoda

4 heures pour concevoir, coder et démontrer un modèle objet.

---

<span class="kicker">Le contexte</span>

# Un cinéma de 3 salles, géré sur un tableur

Cette semaine, l'équipe a vécu :

- une séance annulée : film livré en **copie 35 mm**, salle équipée d'un **projecteur numérique**
- un film numérique impossible à lancer : sa **clé de lecture** avait **expiré** la veille
- **3 billets de trop** vendus pour une salle déjà pleine
- une salle encore en plein **ménage** alors que les spectateurs attendaient devant la porte

<p class="lead mt-6">La direction veut un <mark>noyau logiciel</mark> qui refuse les situations incohérentes au lieu de les laisser arriver.</p>

---

<span class="kicker">Les attendus de conception</span>

# Ce que votre modèle doit contenir

<div class="grid grid-cols-2 gap-8 mt-2">
<div class="box">

### Les 4 piliers

Encapsulation, abstraction, héritage, polymorphisme.

### Au minimum

- une classe abstraite
- une interface
- une relation de composition
- une énumération pour un état
- des héritages pertinents
- un traitement polymorphe, sans test de type

</div>
<div class="box box--accent">

### Et surtout

Chaque comportement métier (B1 à B11) est porté par **l'objet qui détient l'information**.

À vous de trouver **où** ces notions ont du sens, et de **justifier** chaque choix à l'oral.

</div>
</div>

---

<span class="kicker">Les livrables</span>

# Ce que vous rendez

1. **`GLOSSAIRE.md`** : le vocabulaire métier (entités, comportements, règles, états), défini dans vos mots
2. **Un diagramme de classes** : lisible, cohérent avec le code. La notation UML stricte n'est pas exigée
3. **Le code Java** du modèle
4. **Un `Main`** qui rejoue le scénario de démonstration, refus compris, et un `mvn test` **vert**

<div class="source">Énoncé complet : github.com/Coda-Dijon/modelisation-poo · dossier 02-cinecoda</div>

---

<span class="kicker">Les règles du jeu</span>

# Non négociable

<div class="grid grid-cols-2 gap-8 mt-4">
<div class="box box--accent">

### Pas d'IA

ChatGPT, Copilot, Claude, assistants intégrés à l'IDE… L'objectif est de construire **votre** raisonnement de modélisation.

Usage avéré : **0/20**.

</div>
<div class="box">

### Des micro-commits

Un commit à chaque petit pas, avec un message explicite. Votre historique doit montrer l'**évolution de votre réflexion**, hésitations comprises.

Un seul gros commit : **−3**.

</div>
</div>

<p class="mt-6">Évaluation <strong>individuelle</strong>. Java 25+, sans framework ni bibliothèque externe, tout en mémoire.</p>

---

<span class="kicker">Le déroulé</span>

# 4 heures

| Étape | Durée |
| --- | --- |
| Lecture de l'énoncé, glossaire, diagramme de classes | 45 min |
| **Point d'étape** : vous présentez votre diagramme à un autre étudiant, avant de coder | 15 min |
| Code du modèle | 1h45 |
| `Main`, scénario de démonstration, test au vert | 45 min |
| Derniers commits, relecture | 30 min |

<p class="mt-4">Le test d'acceptance compare la sortie de <code>Main</code> au fichier <code>.approved.txt</code>, au caractère près. Lisez-le <strong>avant</strong> de commencer, et ne le modifiez pas.</p>

---

<span class="kicker">Le barème</span>

# Sur 20 points

| # | Critère | Points |
| --- | --- | --- |
| 1 | Vocabulaire métier (`GLOSSAIRE.md`) | 2 |
| 2 | Diagramme de classes | 1 |
| 3 | Conception objet (attendus) | 6 |
| 4 | Règles métier et comportements B1 à B11 | 5 |
| 5 | Démonstration : `Main` et test d'acceptance | 2 |
| 6 | Qualité du code et contraintes techniques | 2 |
| 7 | Historique git en micro-commits | 2 |

<p class="mt-4">Malus : projet qui ne compile pas (−4), <code>.approved.txt</code> ou <code>ConsoleLogger</code> modifié (−3), sortie « en dur » dans <code>Main</code> (−3), framework ou bibliothèque externe (−1).</p>

<div class="source">Barème détaillé : 02-cinecoda/BAREME.md</div>

---
layout: statement
---

# À vous de jouer.

<p>Commencez par les mots. Le code viendra.</p>

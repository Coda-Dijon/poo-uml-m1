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

<div class="icon-cards c4">
<div class="icon-card"><ph-film-reel-duotone /><span class="t">35 mm</span><span class="d">dans une salle numérique</span></div>
<div class="icon-card"><ph-key-duotone /><span class="t">Clé expirée</span><span class="d">la veille</span></div>
<div class="icon-card"><ph-ticket-duotone /><span class="t">+3 billets</span><span class="d">pour une salle pleine</span></div>
<div class="icon-card"><ph-broom-duotone /><span class="t">Ménage</span><span class="d">public devant la porte</span></div>
</div>

<p class="punch">Un noyau qui <mark>refuse l'incohérent</mark>.</p>

<!--
Cette semaine, l'équipe a vécu :
- une séance annulée : film livré en copie 35 mm, salle équipée d'un projecteur numérique
- un film numérique impossible à lancer : sa clé de lecture avait expiré la veille
- 3 billets de trop vendus pour une salle déjà pleine
- une salle encore en plein ménage alors que les spectateurs attendaient devant la porte

La direction veut un noyau logiciel qui refuse les situations incohérentes au lieu de les laisser arriver.
-->

---

<span class="kicker">Les attendus de conception</span>

# Ce que votre modèle doit contenir

<div class="icon-cards c3 compact">
<div class="icon-card"><ph-mask-happy-duotone /><span class="t">Classe abstraite</span></div>
<div class="icon-card"><ph-plug-duotone /><span class="t">Interface</span></div>
<div class="icon-card"><ph-diamond-duotone /><span class="t">Composition</span></div>
<div class="icon-card"><ph-traffic-signal-duotone /><span class="t">Énumération d'état</span></div>
<div class="icon-card"><ph-git-fork-duotone /><span class="t">Héritages pertinents</span></div>
<div class="icon-card"><ph-shapes-duotone /><span class="t">Polymorphisme</span><span class="d">sans test de type</span></div>
</div>

<p class="punch">B1 à B11 : portés par <mark>l'objet qui sait</mark>.</p>

<!--
Les 4 piliers : encapsulation, abstraction, héritage, polymorphisme.
Au minimum : une classe abstraite, une interface, une relation de composition, une énumération pour un état,
des héritages pertinents, un traitement polymorphe sans test de type.

Et surtout : chaque comportement métier (B1 à B11) est porté par l'objet qui détient l'information.
À eux de trouver où ces notions ont du sens, et de justifier chaque choix.
Ne donner aucune indication de conception : c'est ce qui est évalué.
-->

---

<span class="kicker">Les livrables</span>

# Ce que vous rendez

<div class="icon-cards c4">
<div class="icon-card"><ph-book-open-text-duotone /><span class="t">Glossaire</span><span class="d"><code>GLOSSAIRE.md</code></span></div>
<div class="icon-card"><ph-tree-structure-duotone /><span class="t">Diagramme</span><span class="d">cohérent avec le code</span></div>
<div class="icon-card"><ph-code-duotone /><span class="t">Code Java</span><span class="d">le modèle</span></div>
<div class="icon-card is-key"><ph-check-circle-duotone /><span class="t"><code>Main</code></span><span class="d"><code>mvn test</code> vert</span></div>
</div>

<div class="source">Énoncé complet : poo-uml-m1 · exercices/07-cinecoda</div>

<!--
1. GLOSSAIRE.md : le vocabulaire métier (entités, comportements, règles, états), défini dans leurs mots
2. Un diagramme de classes : lisible, cohérent avec le code. La notation UML stricte n'est pas exigée
3. Le code Java du modèle
4. Un Main qui rejoue le scénario de démonstration, refus compris, et un mvn test vert
-->

---

<span class="kicker">Les règles du jeu</span>

# Non négociable

<div class="versus">
<div class="icon-card is-key"><ph-robot-duotone /><span class="t">Pas d'IA</span><span class="d">usage avéré : 0/20</span></div>
<span class="vs">+</span>
<div class="icon-card"><ph-git-commit-duotone /><span class="t">Micro-commits</span><span class="d">un seul gros commit : −3</span></div>
</div>

<p class="punch">Individuel. Java 25+, sans bibliothèque, en mémoire.</p>

<!--
Pas d'IA : ChatGPT, Copilot, Claude, assistants intégrés à l'IDE… L'objectif est de construire leur raisonnement
de modélisation. Usage avéré : 0/20.

Des micro-commits : un commit à chaque petit pas, avec un message explicite. L'historique doit montrer
l'évolution de leur réflexion, hésitations comprises. Un seul gros commit : −3.

Évaluation individuelle. Java 25+, sans framework ni bibliothèque externe, tout en mémoire.
-->

---

<span class="kicker">Le déroulé</span>

# 4 heures

<div class="steps">
<div v-click><span class="n">45 min</span><ph-pencil-simple-line-duotone /><span class="t">Concevoir</span><span class="d">glossaire, diagramme</span></div>
<div v-click class="is-key"><span class="n">15 min</span><ph-users-duotone /><span class="t">Point d'étape</span><span class="d">avec un autre étudiant</span></div>
<div v-click><span class="n">1h45</span><ph-code-duotone /><span class="t">Coder</span><span class="d">le modèle</span></div>
<div v-click><span class="n">45 min</span><ph-check-circle-duotone /><span class="t">Démontrer</span><span class="d"><code>Main</code>, test vert</span></div>
<div v-click><span class="n">30 min</span><ph-git-commit-duotone /><span class="t">Finir</span><span class="d">commits, relecture</span></div>
</div>

<p v-click class="punch">Lisez le <code>.approved.txt</code> <mark>avant</mark>. Ne le modifiez pas.</p>

<!--
- Lecture de l'énoncé, glossaire, diagramme de classes : 45 min
- Point d'étape : chacun présente son diagramme à un autre étudiant, avant de coder : 15 min
- Code du modèle : 1h45
- Main, scénario de démonstration, test au vert : 45 min
- Derniers commits, relecture : 30 min

Le test d'acceptance compare la sortie de Main au fichier .approved.txt, au caractère près.
-->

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

<div class="tags">
  <span>ne compile pas −4</span>
  <span>fichiers fournis modifiés −3</span>
  <span>sortie en dur −3</span>
  <span>bibliothèque externe −1</span>
</div>

<div class="source">Barème détaillé : poo-uml-m1 · exercices/07-cinecoda/BAREME.md</div>

<!--
Malus : projet qui ne compile pas (−4), .approved.txt ou ConsoleLogger modifié (−3),
sortie « en dur » dans Main (−3), framework ou bibliothèque externe (−1).
-->

---
layout: statement
---

# À vous de jouer.

<div class="hero-icon">
<ph-film-slate-duotone />
<p>Commencez par les mots. <mark>Le code viendra.</mark></p>
</div>

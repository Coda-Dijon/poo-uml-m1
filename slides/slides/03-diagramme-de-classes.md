---
layout: section
number: 3
part: Le diagramme de classes
---

# Le diagramme de classes

Du besoin métier à la structure : qui sait quoi, et qui connaît qui.

---

<span class="kicker">Connexion · 10 min</span>

# Lisez ce diagramme à voix haute

```mermaid {scale: 0.75}
classDiagram
    class TimeTraveller {
        -int chronitons
        -List~Integer~ journey
        +jumpTo(targetYear, TimeMachine)
    }
    class TimeMachine {
        <<abstract>>
        +cost(years)* int
    }
    TimeTraveller ..> TimeMachine : utilise
    TimeMachine <|-- Cabin
    TimeMachine <|-- DeLorean
    TimeTraveller ..> JumpRefused : lève
```

<!--
Questions : que veut dire ce pointillé ? Ce triangle ? Ce - et ce + ? Ce * ?
Faire lire chaque flèche par un étudiant différent. Noter les hésitations : ce sont les concepts de la partie.
-->

---

<span class="kicker">Concepts · Du besoin au modèle</span>

# Surligner les noms et les verbes

<div class="versus">
<div class="icon-card"><ph-text-t-duotone /><span class="t">Les noms</span><span class="d">classe, attribut, <code>record</code> ou <code>enum</code> ?</span></div>
<span class="vs">+</span>
<div class="icon-card"><ph-lightning-duotone /><span class="t">Les verbes</span><span class="d">qui détient l'information ?</span></div>
</div>

<p class="punch">= un <mark>glossaire</mark>. Un mot métier, un nom dans le code.</p>

<!--
Les noms sont candidats classes ou attributs. Pour chacun : « a-t-il un comportement, ou seulement une valeur ? »
- comportement → classe
- valeur seule → attribut, ou classe valeur (record)
- ensemble fini de valeurs → énumération

Les verbes sont candidats méthodes. Pour chacun : « qui détient l'information pour le faire ? »
C'est lui qui porte la méthode. C'est le principe Information Expert (GRASP, Craig Larman).

Le résultat de cette étape : un glossaire. Un mot métier = un nom dans le code, partout.
-->

---

<span class="kicker">Concepts · Les relations, de la plus faible à la plus forte</span>

# Qui connaît qui ?

| Relation | Mermaid | Se lit | En Java |
| --- | --- | --- | --- |
| **Dépendance** | `A ..> B` | A **utilise** B | paramètre, variable locale |
| **Association** | `A --> B` | A **connaît** B | attribut |
| **Agrégation** | `A o-- B` | A **regroupe** des B | attribut |
| **Composition** | `A *-- B` | B **n'existe pas** sans A | A crée ses B |
| **Héritage** | `A <\|-- B` | B **est un** A | `extends` |
| **Réalisation** | `A <\|.. B` | B **respecte** A | `implements` |

<!--
De la plus faible à la plus forte.
- Dépendance : A utilise B ponctuellement. B en paramètre ou en variable locale.
- Association : A connaît B durablement. B en attribut.
- Agrégation : A regroupe des B. En Java, exactement comme une association.
- Composition : B n'existe pas sans A. A crée et possède ses B.
- Héritage : B est un A.
- Réalisation : B respecte le contrat A.
-->

---

<span class="kicker">Concepts · Le cas de l'agrégation</span>

# Le losange vide : le lire, pas l'écrire

<div class="grid grid-cols-2 gap-8 mt-4">
<div>

```mermaid {scale: 1.1}
classDiagram
    Playlist o-- Chanson
    Voiture *-- Moteur
```

</div>
<div>

<blockquote class="quote mt-6">
<p class="punch" style="margin-top:0">« Un placebo de modélisation. »</p>
<p class="quote__by">Martin Fowler, UML Distilled</p>
</blockquote>

</div>
</div>

<p class="punch">Dans le doute : <mark>association</mark>.</p>

<!--
- Agrégation : la playlist regroupe des chansons, qui lui survivent.
- Composition : le moteur est créé avec la voiture et disparaît avec elle (dans ce modèle).
- En Java, l'agrégation s'écrit exactement comme une association : elle n'apporte rien au code.

Citation complète de Fowler : « Pensez-y comme à un placebo de modélisation. »

Dans ce cours : association ou composition. Si vous hésitez entre les deux, c'est une association.
-->

---

<span class="kicker">Concepts · Multiplicités</span>

# Combien ?

```mermaid {scale: 0.75}
classDiagram
    direction LR
    Cinema "1" *-- "1..*" Salle : possède
    Salle "1" --> "1" Projecteur : est équipée de
    Seance "0..*" --> "1" Salle : a lieu dans
    Client "1" --> "0..1" CarteFidelite
```

| `1` | `0..1` | `0..*` | `1..*` |
| --- | --- | --- | --- |
| `final`, non nul | `Optional<B>` | `List<B>` non modifiable | vérifiée à la construction |

<!--
- 1 : exactement un. Attribut non nul, final.
- 0..1 : zéro ou un. `Optional<B>` en retour.
- 0..* ou * : zéro ou plus. `List<B>`, renvoyée non modifiable.
- 1..* : au moins un. `List<B>`, vérifiée à la construction.

Lire dans les deux sens : "une séance a lieu dans exactement 1 salle ; une salle accueille 0 ou plusieurs séances".
Le côté où on écrit le chiffre est le côté de la classe comptée.
-->

---

<span class="kicker">Concepts · Visibilités et stéréotypes</span>

# Le reste de la notation

<div class="grid grid-cols-2 gap-8">
<div>

| | |
| --- | --- |
| `+` `-` `#` `~` | public, privé, protégé, package |
| `cost()*` | abstraite |
| `MAX$` | statique |

</div>
<div>

| | |
| --- | --- |
| `<<interface>>` | contrat |
| `<<abstract>>` | non instanciable |
| `<<enumeration>>` | valeurs finies |
| `<<record>>` | classe valeur |

</div>
</div>

<p class="punch">Pas de getters. Seulement ce qui sert la discussion.</p>

<!--
Symboles : + public, - privé, # protégé, ~ package. * après une méthode : abstraite. $ après un membre : statique.
Stéréotypes : `<<interface>>` contrat sans état, `<<abstract>>` classe non instanciable,
`<<enumeration>>` ensemble fini de valeurs, `<<record>>` classe valeur, `<<exception>>` refus métier.

En mode esquisse : seulement les attributs et les méthodes qui servent la discussion.
-->

---

<span class="kicker">Concepts · Pièges courants</span>

# Ce qu'on voit (trop) souvent

<div class="icon-cards c3 compact">
<div class="icon-card is-dashed"><ph-package-duotone /><span class="t">La classe vide</span></div>
<div class="icon-card is-dashed"><ph-copy-duotone /><span class="t"><code>Salle100Places</code></span></div>
<div class="icon-card is-dashed"><ph-database-duotone /><span class="t">La donnée en double</span></div>
<div class="icon-card is-dashed"><ph-git-fork-duotone /><span class="t"><code>Seance extends Salle</code></span></div>
<div class="icon-card is-dashed"><ph-check-square-duotone /><span class="t">L'interface pour la case</span></div>
<div class="icon-card is-dashed"><ph-list-dashes-duotone /><span class="t">40 getters, 0 idée</span></div>
</div>

<!--
- La classe vide « parce que le mot apparaît dans l'énoncé » : une classe doit avoir un comportement.
- Une classe par valeur : Salle100Places. Une variation de donnée est un attribut,
  une variation de comportement est une sous-classe.
- La donnée redondante : stocker l'année actuelle et le carnet de voyage. Tôt ou tard, ils divergent.
- L'héritage pour récupérer du code : Seance extends Salle « pour avoir la capacité ». Une séance utilise une salle.
- L'interface pour cocher la case : jamais utilisée via son type, donc inutile.
- Le diagramme exhaustif : 40 getters, zéro idée.
-->

---
layout: statement
---

<span class="kicker">Pratique · 1h10 · en binôme</span>

# Le Bureau des Objets Perdus du Multivers

<div class="hero-icon">
<ph-planet-duotone />
<p>Tout ce qui se perd dans une dimension finit <mark>ici</mark>.</p>
</div>

---

<span class="kicker">Pratique · Le contexte</span>

# Bienvenue au Bureau

<div class="icon-cards c3">
<div class="icon-card"><ph-globe-hemisphere-west-duotone /><span class="t">Dimensions</span><span class="d">Terre-616, Miroir, Zone Fantôme</span></div>
<div class="icon-card"><ph-drop-duotone /><span class="t">Évaporation</span><span class="d">hors de sa dimension</span></div>
<div class="icon-card"><ph-warning-duotone /><span class="t">Confinement</span><span class="d">pour les objets dangereux</span></div>
<div class="icon-card"><ph-lockers-duotone /><span class="t">Casiers</span><span class="d">en nombre limité</span></div>
<div class="icon-card"><ph-file-text-duotone /><span class="t">Déclaration</span><span class="d">avant de réclamer</span></div>
<div class="icon-card is-key"><ph-hand-palm-duotone /><span class="t">Refus</span><span class="d">4 raisons possibles</span></div>
</div>

<div class="source">Énoncé, scénario et squelette Java : poo-uml-m1 · exercices/03-objets-perdus</div>

<!--
- Des objets trouvés arrivent de différentes dimensions : Terre-616, Dimension Miroir, Zone Fantôme…
- Hors de leur dimension, certains objets sont instables : ils s'évaporent au bout d'un nombre de jours
  propre à leur dimension.
- Les objets dangereux doivent être rangés dans un casier de confinement, les autres dans un casier standard.
  Le bureau a un nombre limité de casiers.
- Un déclarant dépose une déclaration de perte, puis réclame un objet.
- Une restitution est refusée si : le déclarant n'a pas déclaré la perte, l'objet a déjà été restitué,
  il s'est évaporé, ou le déclarant ne vient pas de la même dimension que l'objet.
-->

---

<span class="kicker">Pratique · La mission · 1h10 · binôme</span>

# Du besoin au code

<div class="steps">
<div v-click><span class="n">10 min</span><ph-book-open-text-duotone /><span class="t">Glossaire</span><span class="d"><code>GLOSSAIRE.md</code></span></div>
<div v-click><span class="n">25 min</span><ph-tree-structure-duotone /><span class="t">Diagramme</span><span class="d">avec multiplicités</span></div>
<div v-click><span class="n">10 min</span><ph-users-duotone /><span class="t">Revue croisée</span><span class="d">2 remarques données, 2 reçues</span></div>
<div v-click class="is-key"><span class="n">25 min</span><ph-code-duotone /><span class="t">Code</span><span class="d"><code>mvn test</code> vert</span></div>
</div>

<!--
1. Glossaire : noms, verbes, règles, et qui les porte. Livrable GLOSSAIRE.md.
2. Diagramme de classes avec multiplicités. Livrable MODELE.md en Mermaid.
3. Revue croisée avec un autre binôme : 2 remarques reçues, 2 données.
4. Code du modèle, Main du scénario, test au vert.

Le squelette fournit Main, ConsoleLogger et un test d'approbation qui compare la sortie de Main à la sortie attendue.
-->

---

<span class="kicker">Pratique · Revue croisée · 10 min</span>

# La grille de relecture

| # | Question |
| --- | --- |
| 1 | Chaque classe a un **comportement** ? |
| 2 | Chaque relation a ses **multiplicités** ? |
| 3 | Chaque **règle** a un objet **gardien** ? |
| 4 | Chaque **composition** se justifie ? |
| 5 | Un nouveau casier sans **modifier** l'existant ? |
| 6 | Une donnée **redondante** ? |

<!--
Version longue des questions :
1. Chaque classe a-t-elle au moins un comportement ?
2. Chaque relation a-t-elle ses multiplicités ? Se lisent-elles dans les deux sens ?
3. Chaque règle de l'énoncé a-t-elle un objet gardien identifiable ?
4. Les compositions sont-elles justifiées (« n'existe pas sans ») ?
5. Ajouter une nouvelle sorte de casier demande-t-il de modifier des classes existantes ?
6. Y a-t-il une donnée redondante (stockée alors qu'elle se calcule) ?

Insister sur la question 3 : la règle "s'évaporer" dépend de la dimension ET de la date de dépôt.
Qui a les deux informations ? Laisser chercher.
-->

---

<span class="kicker">Conclusion · 10 min</span>

# Deux diagrammes, deux bonnes réponses ?

<div class="versus">
<div class="icon-card"><ph-tree-structure-duotone /><span class="t">Binôme A</span></div>
<span class="vs">?</span>
<div class="icon-card"><ph-tree-structure-duotone /><span class="t">Binôme B</span></div>
</div>

<p class="punch">Pas juste ou faux : des évolutions <mark>faciles</mark> ou <mark>coûteuses</mark>.</p>

<!--
2 binômes affichent leur diagramme côte à côte.
1. Qu'est-ce qui est identique ? Qu'est-ce qui diffère ?
2. Les deux respectent-ils toutes les règles ?
3. Qu'avez-vous changé entre le diagramme et le code ? Pourquoi ?

Message : un diagramme de classes n'est pas « juste » ou « faux » : il rend certaines évolutions faciles
et d'autres coûteuses.
-->

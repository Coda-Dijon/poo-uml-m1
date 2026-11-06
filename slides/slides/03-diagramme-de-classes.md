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

```mermaid {scale: 0.7}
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

<p class="lead">Que veut dire ce pointillé ? Ce triangle ? Ce <code>-</code> et ce <code>+</code> ? Ce <code>*</code> ?</p>

<!--
Faire lire chaque flèche par un étudiant différent. Noter les hésitations : ce sont les concepts de la partie.
-->

---

<span class="kicker">Concepts · Du besoin au modèle</span>

# Surligner les noms et les verbes

<div class="grid grid-cols-2 gap-8 mt-4">
<div class="box">

### Les noms

Candidats **classes** ou **attributs**.

Pour chacun : *« a-t-il un comportement, ou seulement une valeur ? »*

- comportement → **classe**
- valeur seule → **attribut**, ou classe valeur (`record`)
- ensemble fini de valeurs → **énumération**

</div>
<div class="box">

### Les verbes

Candidats **méthodes**.

Pour chacun : *« qui détient l'information pour le faire ? »*

C'est lui qui porte la méthode. C'est le principe **Information Expert** (GRASP, Craig Larman).

</div>
</div>

<p class="lead mt-6">Le résultat de cette étape : un <mark>glossaire</mark>. Un mot métier = un nom dans le code, partout.</p>

---

<span class="kicker">Concepts · Les relations, de la plus faible à la plus forte</span>

# Qui connaît qui ?

| Relation | Mermaid | Se lit | En Java |
| --- | --- | --- | --- |
| **Dépendance** | `A ..> B` | A **utilise** B, ponctuellement | B en paramètre ou en variable locale |
| **Association** | `A --> B` | A **connaît** B, durablement | B en attribut |
| **Agrégation** | `A o-- B` | A **regroupe** des B | B en attribut (comme l'association) |
| **Composition** | `A *-- B` | B **n'existe pas** sans A | A crée et possède ses B |
| **Héritage** | `A <\|-- B` | B **est un** A | `B extends A` |
| **Réalisation** | `A <\|.. B` | B **respecte le contrat** A | `B implements A` |

---

<span class="kicker">Concepts · Le cas de l'agrégation</span>

# Le losange vide : savoir le lire, éviter de l'écrire

<div class="grid grid-cols-2 gap-8 mt-4">
<div>

```mermaid
classDiagram
    Playlist o-- Chanson
    Voiture *-- Moteur
```

</div>
<div>

- **Agrégation** : la playlist regroupe des chansons, qui lui survivent.
- **Composition** : le moteur est créé avec la voiture et disparaît avec elle *(dans ce modèle)*.
- En Java, l'agrégation s'écrit **exactement** comme une association.

</div>
</div>

<blockquote class="quote mt-6">
<p>« Pensez-y comme à un placebo de modélisation. »</p>
<p class="quote__by">Martin Fowler, UML Distilled, à propos de l'agrégation</p>
</blockquote>

<p class="mt-4">Dans ce cours : <strong>association</strong> ou <strong>composition</strong>. Si vous hésitez entre les deux, c'est une association.</p>

---

<span class="kicker">Concepts · Multiplicités</span>

# Combien ?

```mermaid {scale: 0.65}
classDiagram
    direction LR
    Cinema "1" *-- "1..*" Salle : possède
    Salle "1" --> "1" Projecteur : est équipée de
    Seance "0..*" --> "1" Salle : a lieu dans
    Client "1" --> "0..1" CarteFidelite
```

| Notation | Sens | Souvent en Java |
| --- | --- | --- |
| `1` | exactement un | attribut non nul, `final` |
| `0..1` | zéro ou un | `Optional<B>` en retour |
| `0..*` ou `*` | zéro ou plus | `List<B>`, renvoyée non modifiable |
| `1..*` | au moins un | `List<B>`, vérifiée à la construction |

<!--
Lire dans les deux sens : "une séance a lieu dans exactement 1 salle ; une salle accueille 0 ou plusieurs séances".
Le côté où on écrit le chiffre est le côté de la classe comptée.
-->

---

<span class="kicker">Concepts · Visibilités et stéréotypes</span>

# Le reste de la notation

<div class="grid grid-cols-2 gap-8">
<div>

| Symbole | Sens |
| --- | --- |
| `+` | public |
| `-` | privé |
| `#` | protégé |
| `~` | package |
| `*` après une méthode | abstraite |
| `$` après un membre | statique |

</div>
<div>

| Stéréotype | Sens |
| --- | --- |
| `<<interface>>` | contrat sans état |
| `<<abstract>>` | classe non instanciable |
| `<<enumeration>>` | ensemble fini de valeurs |
| `<<record>>` | classe valeur |
| `<<exception>>` | refus métier |

</div>
</div>

<p class="mt-6">En mode esquisse : seulement les attributs et les méthodes <strong>qui servent la discussion</strong>. Pas de getters.</p>

---

<span class="kicker">Concepts · Pièges courants</span>

# Ce qu'on voit (trop) souvent

- **La classe vide** « parce que le mot apparaît dans l'énoncé » : une classe doit avoir un **comportement**.
- **Une classe par valeur** : `Salle100Places`. Une variation de **donnée** est un attribut, une variation de **comportement** est une sous-classe.
- **La donnée redondante** : stocker l'année actuelle **et** le carnet de voyage. Tôt ou tard, ils divergent.
- **L'héritage pour récupérer du code** : `Seance extends Salle` « pour avoir la capacité ». Une séance **utilise** une salle.
- **L'interface pour cocher la case** : jamais utilisée via son type, donc inutile.
- **Le diagramme exhaustif** : 40 getters, zéro idée.

---
layout: statement
---

<span class="kicker">Pratique · 1h10 · en binôme</span>

# Le Bureau des Objets Perdus du Multivers

Tout ce qui se perd dans une dimension finit quelque part. Ici.

---

<span class="kicker">Pratique · Le contexte</span>

# Bienvenue au Bureau

- Des **objets trouvés** arrivent de différentes **dimensions** : Terre-616, Dimension Miroir, Zone Fantôme…
- Hors de leur dimension, certains objets sont **instables** : ils **s'évaporent** au bout d'un nombre de jours propre à leur dimension.
- Les objets **dangereux** doivent être rangés dans un **casier de confinement**, les autres dans un casier standard. Le bureau a un nombre limité de casiers.
- Un **déclarant** dépose une **déclaration de perte**, puis **réclame** un objet.
- Une restitution est refusée si le déclarant n'a pas déclaré la perte, si l'objet a déjà été restitué, s'il s'est évaporé, ou si le déclarant ne vient pas de la même dimension que l'objet.

<div class="source">Énoncé complet, scénario et squelette Java : poo-uml-m1 · exercices/03-objets-perdus</div>

---

<span class="kicker">Pratique · La mission</span>

# Du besoin au code

<span class="timer">1h10 · binôme</span>

| Étape | Durée | Livrable |
| --- | --- | --- |
| 1. Glossaire : noms, verbes, règles, et qui les porte | 10 min | `GLOSSAIRE.md` |
| 2. Diagramme de classes avec **multiplicités** | 25 min | `MODELE.md` en Mermaid |
| 3. Revue croisée avec un autre binôme | 10 min | 2 remarques reçues, 2 données |
| 4. Code du modèle, `Main` du scénario, test au vert | 25 min | `mvn test` |

<p class="mt-4">Le squelette fournit <code>Main</code>, <code>ConsoleLogger</code> et un test d'approbation qui compare la sortie de <code>Main</code> à la sortie attendue.</p>

---

<span class="kicker">Pratique · Revue croisée · 10 min</span>

# La grille de relecture

| # | Question | Oui / Non |
| --- | --- | --- |
| 1 | Chaque classe a-t-elle au moins un **comportement** ? | |
| 2 | Chaque relation a-t-elle ses **multiplicités** ? Se lisent-elles dans les deux sens ? | |
| 3 | Chaque **règle** de l'énoncé a-t-elle un objet **gardien** identifiable ? | |
| 4 | Les **compositions** sont-elles justifiées (« n'existe pas sans ») ? | |
| 5 | Ajouter une nouvelle sorte de casier demande-t-il de modifier des classes existantes ? | |
| 6 | Y a-t-il une donnée **redondante** (stockée alors qu'elle se calcule) ? | |

<!--
Insister sur la question 3 : la règle "s'évaporer" dépend de la dimension ET de la date de dépôt.
Qui a les deux informations ? Laisser chercher.
-->

---

<span class="kicker">Conclusion · 10 min</span>

# Deux diagrammes, deux bonnes réponses ?

2 binômes affichent leur diagramme côte à côte.

1. Qu'est-ce qui est **identique** ? Qu'est-ce qui **diffère** ?
2. Les deux respectent-ils **toutes** les règles ?
3. Qu'avez-vous **changé** entre le diagramme et le code ? Pourquoi ?

<p class="lead mt-8">Un diagramme de classes n'est pas « juste » ou « faux » : il rend certaines évolutions <mark>faciles</mark> et d'autres <mark>coûteuses</mark>.</p>

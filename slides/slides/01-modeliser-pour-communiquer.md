---
layout: section
number: 1
part: Modéliser pour communiquer
---

# Modéliser pour communiquer

Pourquoi dessiner avant de coder, et pourquoi pas trop.

---

<span class="kicker">Connexion · 5 min</span>

# Le malentendu qui vous a coûté cher

> Racontez la dernière fois qu'un **malentendu** entre devs, ou avec le métier, vous a fait perdre du temps.
>
> Qu'est-ce qui aurait pu l'éviter ?

<div class="tags">
  <span>1 min seul</span>
  <span>2 min en binôme</span>
  <span>2 min en commun</span>
</div>

<!--
Faire ressortir : vocabulaire différent pour la même chose, hypothèses implicites,
"je pensais que c'était évident". Noter les mots au tableau, on y reviendra.
-->

---

<span class="kicker">Connexion · 5 min · sans note, sans pression</span>

# Quiz de positionnement

1. Un diagramme UML doit-il décrire **toutes** les classes du système ?
2. Que signifie un **losange plein** entre `A` et `B` ?
3. Pour ajouter un nouveau type de billet **sans modifier** le code existant, sur quel pilier objet vous appuyez-vous ?
4. Quelle différence entre une **classe abstraite** et une **interface** ?
5. À quoi sert un **diagramme de séquence** ?
6. « Préférer la **composition** à l'héritage » : ça veut dire quoi ?

<p class="lead mt-6">Notez vos réponses. On les corrige ensemble à la fin de la partie 6.</p>

---

<span class="kicker">Concepts</span>

# Pourquoi modéliser ?

<div class="grid grid-cols-3 gap-6 mt-6">
<div class="box">

### Réfléchir

Un dessin coûte 5 minutes. Un mauvais découpage coûte des semaines de refactoring.

</div>
<div class="box">

### Communiquer

Le code dit **comment**. Le modèle dit **qui fait quoi** et **pourquoi**, à des gens qui ne liront pas 40 fichiers.

</div>
<div class="box">

### Décider

Comparer 2 options sur un tableau blanc, avant d'en avoir codé une seule.

</div>
</div>

<blockquote class="quote mt-10">
<p>« Tous les modèles sont faux, mais certains sont utiles. »</p>
<p class="quote__by">George Box</p>
</blockquote>

<!--
Un modèle est une simplification volontaire. Sa valeur se mesure à la qualité de la conversation qu'il provoque,
pas à son exhaustivité.
-->

---

<span class="kicker">Concepts · Martin Fowler, UML Distilled</span>

# 3 façons d'utiliser UML

| Mode | Pour quoi faire | Ce que ça donne |
| --- | --- | --- |
| **Esquisse** | Explorer, discuter, expliquer | Quelques classes, au tableau, jetables |
| **Plan détaillé** | Spécifier avant qu'une autre équipe code | Des centaines de classes, vite périmées |
| **Langage de programmation** | Générer le code depuis le modèle (MDA) | Promesse des années 2000, peu tenue |

<p class="lead mt-8">Dans ce cours, on vise <mark>l'esquisse</mark> : juste assez de modèle pour se comprendre et décider.</p>

<!--
Anecdote type : le classeur de diagrammes UML exhaustifs produit en début de projet, jamais relu,
faux au bout de 3 sprints. Le diagramme qui a vraiment servi, c'est celui dessiné en 5 minutes
pendant une discussion, puis pris en photo.
-->

---

<span class="kicker">Concepts</span>

# UML, c'est 14 diagrammes. On en garde 2 (et demi).

<div class="grid grid-cols-2 gap-8 mt-4">
<div class="box box--accent">

### Ce qu'on pratique

- **Diagramme de classes** : la structure, qui sait quoi
- **Diagramme de séquence** : la dynamique, qui appelle qui
- *Diagramme d'états* : le cycle de vie d'un objet (CinéCoda)

</div>
<div class="box">

### Ce qu'on laisse de côté

Cas d'utilisation, activités, composants, déploiement, objets, paquetages, communication, temps, structure composite, profils, vue d'ensemble des interactions…

</div>
</div>

<p class="mt-6">Et on les écrit en <strong>Mermaid</strong> : du texte, versionné à côté du code, relu en code review.</p>

---

<span class="kicker">Concepts · Mermaid</span>

# Un diagramme, c'est du texte

<div class="grid grid-cols-2 gap-8">
<div>

```text
classDiagram
    class TimeTraveller {
        -int chronitons
        +jumpTo(year, machine)
    }
    class TimeMachine {
        <<abstract>>
        +cost(years)* int
    }
    TimeTraveller ..> TimeMachine
    TimeMachine <|-- DeLorean
```

</div>
<div>

```mermaid {scale: 0.9}
classDiagram
    class TimeTraveller {
        -int chronitons
        +jumpTo(year, machine)
    }
    class TimeMachine {
        <<abstract>>
        +cost(years)* int
    }
    TimeTraveller ..> TimeMachine
    TimeMachine <|-- DeLorean
```

</div>
</div>

<div class="source">Éditeur en ligne : mermaid.live · Rendu natif dans GitHub, GitLab, IntelliJ, VS Code.</div>

---

<span class="kicker">Pratique · 15 min · en binôme</span>

# Le téléphone arabe du modèle

<span class="timer">15 min</span>

1. Chaque binôme reçoit un **besoin** de quelques lignes (A ou B). *5 min*
2. Vous le **dessinez** en diagramme de classes. Aucun texte en dehors du diagramme. *5 min*
3. Vous passez **seulement le dessin** à un binôme qui a l'autre besoin. Il **réécrit le besoin** à partir du dessin. *3 min*
4. On compare le besoin réécrit et l'original. *2 min*

<p class="lead mt-6">Qu'est-ce que le dessin a perdu ? Qu'est-ce qu'il a ajouté ?</p>

<!--
Besoin A, la Guilde des aventuriers :
"Une guilde accepte des quêtes. Chaque quête a une récompense en pièces d'or et un niveau requis.
Un aventurier ne peut accepter une quête que si son niveau est suffisant, et au plus 2 quêtes à la fois.
Une quête se fait en groupe de 1 à 4 aventuriers. Quand la quête est terminée, la récompense est partagée
à parts égales entre les membres du groupe."

Besoin B, le Zoo des créatures mythiques :
"Chaque créature appartient à une espèce, qui définit son régime : herbivore, carnivore ou lumivore.
Un soigneur n'a le droit de nourrir que les espèces pour lesquelles il est certifié.
Une créature est nourrie au plus 2 fois par jour. Les créatures d'un même enclos doivent avoir le même régime."

Ce qui se perd presque toujours : les règles (niveau suffisant, au plus 2), le "pourquoi".
Ce qui se garde bien : les noms, les liens, les multiplicités quand elles sont écrites.
Conclusion attendue : un diagramme ne remplace pas la conversation, il la soutient.
-->

---

<span class="kicker">Conclusion · 5 min</span>

# Ce qu'un diagramme dit, et ce qu'il tait

<div class="grid grid-cols-2 gap-8 mt-4">
<div class="box">

### Il montre bien

- les concepts et leur nom
- qui connaît qui
- combien (multiplicités)

</div>
<div class="box">

### Il montre mal

- les règles métier
- les intentions
- ce qui a été écarté, et pourquoi

</div>
</div>

<p class="lead mt-8">Complétez la phrase : <mark>« Un bon diagramme, c'est un diagramme qui… »</mark></p>

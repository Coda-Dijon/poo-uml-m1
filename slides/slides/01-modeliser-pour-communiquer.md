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

<div class="hero-icon">
<ph-chat-centered-slash-duotone />
<p>La dernière fois qu'un <mark>malentendu</mark> vous a fait perdre du temps ?</p>
</div>

<div class="tags">
  <span>1 min seul</span>
  <span>2 min en binôme</span>
  <span>2 min en commun</span>
</div>

<!--
Consigne : racontez la dernière fois qu'un malentendu entre devs, ou avec le métier, vous a fait perdre du temps.
Qu'est-ce qui aurait pu l'éviter ?

1 min seul, 2 min en binôme, 2 min en commun.

Faire ressortir : vocabulaire différent pour la même chose, hypothèses implicites,
"je pensais que c'était évident". Noter les mots au tableau, on y reviendra.
-->

---

<span class="kicker">Connexion · 5 min · sans note, sans pression</span>

# Quiz de positionnement

<div class="icon-cards c3 compact">
<div class="icon-card"><span class="t">1 · Toutes les classes ?</span></div>
<div class="icon-card"><span class="t">2 · Le losange plein ◆</span></div>
<div class="icon-card"><span class="t">3 · Ajouter sans modifier</span></div>
<div class="icon-card"><span class="t">4 · Abstraite ou interface ?</span></div>
<div class="icon-card"><span class="t">5 · À quoi sert la séquence ?</span></div>
<div class="icon-card"><span class="t">6 · Composition > héritage ?</span></div>
</div>

<p class="lead mt-6">Réponses à la fin de la partie 6.</p>

<!--
Lire les questions à voix haute, les étudiants notent leurs réponses sur papier.
1. Un diagramme UML doit-il décrire toutes les classes du système ?
2. Que signifie un losange plein entre A et B ?
3. Pour ajouter un nouveau type de billet sans modifier le code existant, sur quel pilier objet vous appuyez-vous ?
4. Quelle différence entre une classe abstraite et une interface ?
5. À quoi sert un diagramme de séquence ?
6. « Préférer la composition à l'héritage » : ça veut dire quoi ?

On corrige ensemble à la fin de la partie 6 (slide "Les réponses").
-->

---

<span class="kicker">Concepts</span>

# Pourquoi modéliser ?

<div class="icon-cards c3">
<div class="icon-card"><ph-brain-duotone /><span class="t">Réfléchir</span><span class="d">5 min de dessin contre des semaines de refactoring</span></div>
<div class="icon-card"><ph-users-three-duotone /><span class="t">Communiquer</span><span class="d">qui fait quoi, et pourquoi</span></div>
<div class="icon-card"><ph-signpost-duotone /><span class="t">Décider</span><span class="d">comparer avant de coder</span></div>
</div>

<blockquote class="quote mt-10">
<p>« Tous les modèles sont faux, mais certains sont utiles. »</p>
<p class="quote__by">George Box</p>
</blockquote>

<!--
- Réfléchir : un dessin coûte 5 minutes. Un mauvais découpage coûte des semaines de refactoring.
- Communiquer : le code dit comment. Le modèle dit qui fait quoi et pourquoi, à des gens qui ne liront pas 40 fichiers.
- Décider : comparer 2 options sur un tableau blanc, avant d'en avoir codé une seule.

Un modèle est une simplification volontaire. Sa valeur se mesure à la qualité de la conversation qu'il provoque,
pas à son exhaustivité.
-->

---

<span class="kicker">Concepts · Martin Fowler, UML Distilled</span>

# 3 façons d'utiliser UML

<div class="icon-cards c3">
<div class="icon-card is-key"><ph-pencil-simple-line-duotone /><span class="t">Esquisse</span><span class="d">au tableau, jetable</span></div>
<div class="icon-card is-dashed"><ph-blueprint-duotone /><span class="t">Plan détaillé</span><span class="d">exhaustif, vite périmé</span></div>
<div class="icon-card is-dashed"><ph-gear-six-duotone /><span class="t">Langage</span><span class="d">génère le code, promesse peu tenue</span></div>
</div>

<p class="punch">Ici, on vise <mark>l'esquisse</mark>.</p>

<!--
- Esquisse : explorer, discuter, expliquer. Quelques classes, au tableau, jetables.
- Plan détaillé : spécifier avant qu'une autre équipe code. Des centaines de classes, vite périmées.
- Langage de programmation : générer le code depuis le modèle (MDA). Promesse des années 2000, peu tenue.

Dans ce cours : juste assez de modèle pour se comprendre et décider.

Anecdote type : le classeur de diagrammes UML exhaustifs produit en début de projet, jamais relu,
faux au bout de 3 sprints. Le diagramme qui a vraiment servi, c'est celui dessiné en 5 minutes
pendant une discussion, puis pris en photo.
-->

---

<span class="kicker">Concepts</span>

# UML, c'est 14 diagrammes. On en garde 2 (et demi).

<div class="icon-cards c3">
<div class="icon-card is-key"><ph-tree-structure-duotone /><span class="t">Classes</span><span class="d">la structure : qui sait quoi</span></div>
<div class="icon-card is-key"><ph-arrows-left-right-duotone /><span class="t">Séquence</span><span class="d">la dynamique : qui appelle qui</span></div>
<div class="icon-card is-dashed"><ph-traffic-signal-duotone /><span class="t">États</span><span class="d">le cycle de vie, pour CinéCoda</span></div>
</div>

<!--
Ce qu'on laisse de côté : cas d'utilisation, activités, composants, déploiement, objets, paquetages,
communication, temps, structure composite, profils, vue d'ensemble des interactions…

Ils ont leur utilité, mais dans la vie d'un dev, ce sont les classes et les séquences qu'on dessine
le plus souvent au tableau. Le diagramme d'états est "le demi" : utile dès qu'un objet a un cycle de vie
(une séance CinéCoda : planifiée, ouverte, complète, annulée…).
-->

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

<div class="source">mermaid.live · rendu natif dans GitHub, GitLab, IntelliJ, VS Code</div>

<!--
Pourquoi Mermaid : du texte, versionné à côté du code, relu en code review, diffable.
Pas d'outil propriétaire, pas de fichier binaire qui périme dans un coin du Drive.
Faire ouvrir mermaid.live maintenant : ils en auront besoin dans 2 minutes.
-->

---

<span class="kicker">Pratique · 15 min · en binôme</span>

# Le téléphone arabe du modèle

<div class="steps">
<div v-click><span class="n">5 min</span><ph-pencil-simple-line-duotone /><span class="t">Dessiner</span><span class="d">votre besoin, sans texte</span></div>
<div v-click><span class="n">→</span><ph-swap-duotone /><span class="t">Échanger</span><span class="d">seulement le dessin</span></div>
<div v-click><span class="n">3 min</span><ph-note-pencil-duotone /><span class="t">Réécrire</span><span class="d">le besoin de l'autre</span></div>
<div v-click class="is-key"><span class="n">2 min</span><ph-magnifying-glass-duotone /><span class="t">Comparer</span><span class="d">perdu ? ajouté ?</span></div>
</div>

<!--
Déroulé :
1. Chaque binôme reçoit un besoin de quelques lignes (A ou B), le lit (5 min en tout avec le dessin).
2. Il le dessine en diagramme de classes. Aucun texte en dehors du diagramme.
3. Il passe seulement le dessin à un binôme qui a l'autre besoin. Celui-ci réécrit le besoin à partir du dessin. 3 min.
4. On compare le besoin réécrit et l'original. 2 min.
Question : qu'est-ce que le dessin a perdu ? Qu'est-ce qu'il a ajouté ?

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

<div class="versus">
<div class="icon-card is-key"><ph-eye-duotone /><span class="t">Il montre</span><span class="d">les concepts · qui connaît qui · combien</span></div>
<span class="vs">≠</span>
<div class="icon-card is-dashed"><ph-eye-slash-duotone /><span class="t">Il tait</span><span class="d">les règles · les intentions · ce qui a été écarté</span></div>
</div>

<p class="punch">« Un bon diagramme, c'est un diagramme qui… »</p>

<!--
Il montre bien : les concepts et leur nom, qui connaît qui, combien (multiplicités).
Il montre mal : les règles métier, les intentions, ce qui a été écarté et pourquoi.

Faire compléter la phrase par 3 ou 4 étudiants. Réponses typiques : "…provoque la bonne discussion",
"…tient sur un tableau", "…se lit sans légende".
-->

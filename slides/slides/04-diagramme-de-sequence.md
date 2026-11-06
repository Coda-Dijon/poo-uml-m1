---
layout: section
number: 4
part: Le diagramme de séquence
---

# Le diagramme de séquence

Lire le code pour comprendre qui fait quoi, et dans quel ordre.

---

<span class="kicker">Connexion · 10 min</span>

# Qui appelle qui quand Marty saute en 1955 ?

<div class="hero-icon">
<ph-eye-closed-duotone />
<p>Sans regarder le code. <mark>Puis vérifiez.</mark></p>
</div>

<!--
Consigne : sans regarder le code de ChronoTours, listez dans l'ordre les objets et les méthodes appelées
quand Main fait sauter Marty en 1955 avec la DeLorean.
Puis ouvrez le code et vérifiez. Qu'aviez-vous oublié ?

Souvent oublié : checkRange() appelé même pour la DeLorean (méthode par défaut), quote() qui appelle cost(),
l'ordre "vérifier puis modifier".
-->

---

<span class="kicker">Concepts · La notation</span>

# Une ligne de vie par objet, une flèche par message

<div class="grid grid-cols-2 gap-8">
<div>

```text
sequenceDiagram
    participant M as Main
    participant T as marty : TimeTraveller
    participant D as : DeLorean
    M->>+T: jumpTo(1955, delorean)
    T->>D: checkRange(71)
    T->>+D: cost(71)
    D-->>-T: 30
    T-->>-M: 
```

</div>
<div>

```mermaid {scale: 0.9}
sequenceDiagram
    participant M as Main
    participant T as marty : TimeTraveller
    participant D as : DeLorean
    M->>+T: jumpTo(1955, delorean)
    T->>D: checkRange(71)
    T->>+D: cost(71)
    D-->>-T: 30
    T-->>-M: 
```

</div>
</div>

<!--
Syntaxe Mermaid :
- flèche pleine (->>) : appel
- flèche pointillée (tirets, double chevron) : retour
- + / - activation (le rectangle sur la ligne de vie)
- "objet : Classe" pour nommer une instance, ": Classe" pour une instance anonyme
-->

---

<span class="kicker">Concepts · Les fragments</span>

# Les alternatives et les boucles

<div class="grid grid-cols-2 gap-8">
<div>

```mermaid {scale: 0.85}
sequenceDiagram
    participant M as Main
    participant T as marty : TimeTraveller
    M->>+T: jumpTo(1850, delorean)
    alt année avant 1885
        T--xM: JumpRefused
    else année valide
        T->>T: chronitons -= cost
        T-->>M: 
    end
    deactivate T
```

</div>
<div>

| | |
| --- | --- |
| `alt` / `else` | si / sinon |
| `opt` | si |
| `loop` | répétition |
| `par` | en parallèle |
| `--x` | arrêt net |

</div>
</div>

<!--
- alt / else : si / sinon
- opt : si, sans sinon
- loop : répétition
- par : en parallèle
- Note over A,B : commentaire
- tirets puis x : un message qui s'arrête net, ici une exception.
-->

---

<span class="kicker">Concepts · Rétro-ingénierie</span>

# Du code au diagramme de séquence

<div class="steps">
<div v-click><span class="n">1</span><ph-target-duotone /><span class="t">Un scénario</span><span class="d">pas tout le système</span></div>
<div v-click><span class="n">2</span><ph-door-open-duotone /><span class="t">Le point d'entrée</span><span class="d">contrôleur, <code>Main</code></span></div>
<div v-click><span class="n">3</span><ph-footprints-duotone /><span class="t">Suivre</span><span class="d">chaque appel</span></div>
<div v-click><span class="n">4</span><ph-scissors-duotone /><span class="t">Omettre</span><span class="d">framework, getters</span></div>
<div v-click class="is-key"><span class="n">5</span><ph-git-branch-duotone /><span class="t">Les erreurs</span><span class="d">avec <code>alt</code></span></div>
</div>

<p v-click class="punch">Choisi, pas exhaustif.</p>

<!--
1. Choisir un scénario précis : une requête, un cas nominal. Pas « tout le système ».
2. Partir du point d'entrée : contrôleur, Main, handler de message.
3. Suivre chaque appel, une ligne de vie par objet rencontré.
4. Décider quoi omettre : le framework, les getters, les mappers triviaux. Le noter dans une Note.
5. Ajouter les chemins d'erreur avec alt, une fois le nominal posé.

Les outils (IntelliJ Sequence Diagram, plugins) génèrent des séquences exhaustives illisibles.
L'exercice est de faire des choix : quels objets comptent pour la question qu'on se pose ?
-->

---

<span class="kicker">Concepts · Ce que la séquence révèle</span>

# Lire le design dans les flèches

<div class="grid grid-cols-2 gap-8 mt-2">
<div>
<span class="code-duo__label"><ph-x-circle-duotone /> L'objet questionné</span>

```mermaid {scale: 1.15}
sequenceDiagram
    participant S as Service
    participant C as Compte
    S->>C: getSolde()
    S->>C: getDecouvert()
    S->>C: setSolde(s - m)
```

</div>
<div>
<span class="code-duo__label"><ph-check-circle-duotone /> Tell, don't ask</span>

```mermaid {scale: 1.15}
sequenceDiagram
    participant S as Service
    participant C as Compte
    S->>C: debiter(m)
```

</div>
</div>

<!--
À gauche, signal faible : beaucoup de get puis un set. La règle est dans le service,
le compte n'est qu'un sac de données.
À droite : on demande à l'objet d'agir. La règle vit avec la donnée.
Sur une séquence, ça se voit immédiatement : un éventail de flèches courtes vers le même objet.
-->

---

<span class="kicker">Pratique A · 35 min · en binôme</span>

# ChronoTours, version hexagonale

<div class="steps">
<div v-click><span class="n">20 min</span><ph-path-duotone /><span class="t">Nominal</span><span class="d">de HTTP à la sauvegarde</span></div>
<div v-click><span class="n">10 min</span><ph-prohibit-duotone /><span class="t">Refus</span><span class="d">où va <code>JumpRefused</code> ?</span></div>
<div v-click class="is-key"><span class="n">5 min</span><ph-scales-duotone /><span class="t">Comparer</span><span class="d">avec le <code>Main</code> console</span></div>
</div>

<p v-click class="punch"><code>POST /travellers/{id}/jumps</code></p>

<div class="source">Code : github.com/Coda-Dijon/modelisation-poo · branche correction · 01-chronotours/java · point d'entrée : infrastructure/web/JumpController</div>

<!--
ChronoTours est devenu une API REST (Spring Boot, JPA, architecture hexagonale).
1. Reconstruisez la séquence de POST /travellers/{id}/jumps, chemin nominal : de la requête HTTP à la sauvegarde. 20 min
2. Ajoutez le chemin du refus avec un alt : que devient JumpRefused ? Quel code HTTP ? 10 min
3. Comparez avec la séquence du Main console : qu'a apporté l'hexagone, qu'a-t-il coûté ? 5 min

Indices si un binôme est bloqué :
- le contrôleur ne fait que traduire : JumpRequest -> JumpInTimeCommand
- le use case JumpInTime orchestre : charger, faire sauter, sauvegarder
- le domaine ne connaît ni Spring, ni JPA
-->

---

<span class="kicker">Pratique A · Une solution</span>

# `POST /travellers/{id}/jumps`

```mermaid {scale: 0.45}
sequenceDiagram
    actor C as Client HTTP
    participant W as JumpController
    participant U as JumpInTime
    participant R as TravellerRepository
    participant T as : TimeTraveller
    participant M as : TimeMachine
    C->>+W: POST /jumps {machine, targetYear}
    W->>+U: handle(JumpInTimeCommand)
    U->>+R: getById(travellerId)
    Note right of R: JPA + mapper → TimeTraveller.restore(snapshot)
    R-->>-U: traveller
    U->>U: command.machine().machine()
    U->>+T: jumpTo(targetYear, machine)
    T->>M: checkRange(distance)
    T->>M: cost(distance)
    alt saut refusé
        T--xU: JumpRefused
        U--xW: JumpRefused
        W--xC: 422 ProblemDetail (via ApiExceptionHandler)
    else saut accepté
        T-->>-U: 
        U->>R: save(traveller)
        U-->>-W: 
        W-->>-C: 204 No Content
    end
```

<!--
À montrer après l'exercice. Points de débrief :
- le domaine (TimeTraveller, TimeMachine) est identique à la version console : c'est l'intérêt de l'hexagone
- le use case n'a aucune règle métier : il orchestre
- l'exception traverse les couches, c'est ApiExceptionHandler qui la traduit en HTTP 422
- coût : 6 objets au lieu de 3 pour le même saut, plus de fichiers, plus d'indirections
-->

---

<span class="kicker">Pratique B · 20 min · entre binômes</span>

# La séquence de votre propre code

<div class="hero-icon">
<ph-hand-palm-duotone />
<p>« Réclamer un objet », dans <mark>votre</mark> code des Objets Perdus.</p>
</div>

<div class="tags">
  <span>10 min dessiner</span>
  <span>10 min comparer</span>
</div>

<!--
1. Dessinez la séquence de « réclamer un objet » dans votre code des Objets Perdus (partie 3). 10 min
2. Échangez avec un autre binôme et comparez. 10 min

Questions pour la comparaison :
- Qui pose des questions, qui décide ?
- Où est vérifiée la règle « l'objet s'est évaporé » ?
- Une ligne de vie fait-elle presque tout le travail ? (signe d'une classe "Dieu")
-->

---

<span class="kicker">Pratique C · 10 min · concevoir avant de coder</span>

# Et maintenant, dans l'autre sens

<div class="hero-icon">
<ph-battery-charging-duotone />
<p>Une recharge de chronitons, <mark>seulement à l'agence</mark>. Dessinez avant de coder.</p>
</div>

<p class="punch">Une flèche = une méthode conçue.</p>

<!--
L'agence veut une recharge de chronitons, possible uniquement à l'agence (en 2026).
1. Dessinez la séquence de POST /travellers/{id}/recharges avant d'écrire la moindre ligne.
2. Listez les méthodes et les classes que votre diagramme fait apparaître.

Chaque flèche dessinée est une méthode qu'on vient de concevoir, et un objet à qui on vient de donner une responsabilité.

Attendu : un nouveau use case RechargeChronitons, une méthode TimeTraveller.recharge(amount)
qui vérifie currentYear() == AGENCY_YEAR (la règle dans le domaine), le même repository.
Le contrôleur peut être un nouveau RechargeController ou une méthode de plus dans TravellerController.
-->

---

<span class="kicker">Conclusion · 10 min</span>

# Classes ou séquence ?

<div class="versus">
<div class="icon-card"><ph-tree-structure-duotone /><span class="t">Classes</span><span class="d">la structure · vrai pour tous les scénarios</span></div>
<span class="vs">+</span>
<div class="icon-card"><ph-arrows-left-right-duotone /><span class="t">Séquence</span><span class="d">la dynamique · vrai pour un scénario</span></div>
</div>

<p class="punch">« Face à un code inconnu, je… »</p>

<!--
Classes : la structure, qui connaît qui, vrai pour tous les scénarios.
Séquence : la dynamique, qui appelle qui et dans quel ordre, vrai pour un scénario.

Faire compléter : « La prochaine fois que j'arrive sur un code inconnu, je… »
-->

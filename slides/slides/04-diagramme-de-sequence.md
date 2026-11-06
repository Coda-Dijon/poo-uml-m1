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

> **Sans regarder le code** de ChronoTours, listez dans l'ordre les objets et les méthodes appelées quand `Main` fait sauter Marty en 1955 avec la DeLorean.

<p class="lead mt-8">Puis ouvrez le code et vérifiez. Qu'aviez-vous oublié ?</p>

<!--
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

```mermaid {scale: 0.85}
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

`->>` appel · `-->>` retour · `+` / `-` activation · `objet : Classe` pour nommer une instance

---

<span class="kicker">Concepts · Les fragments</span>

# Les alternatives et les boucles

<div class="grid grid-cols-2 gap-8">
<div>

```mermaid {scale: 0.75}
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

| Fragment | Sens |
| --- | --- |
| `alt` / `else` | si / sinon |
| `opt` | si, sans sinon |
| `loop` | répétition |
| `par` | en parallèle |
| `Note over A,B` | commentaire |

<p class="mt-4"><code>--x</code> : un message qui s'arrête net, ici une exception.</p>

</div>
</div>

---

<span class="kicker">Concepts · Rétro-ingénierie</span>

# Du code au diagramme de séquence

1. **Choisir un scénario précis** : une requête, un cas nominal. Pas « tout le système ».
2. **Partir du point d'entrée** : contrôleur, `Main`, handler de message.
3. **Suivre chaque appel**, une ligne de vie par objet rencontré.
4. **Décider quoi omettre** : le framework, les getters, les mappers triviaux. Le notez dans une `Note`.
5. **Ajouter les chemins d'erreur** avec `alt`, une fois le nominal posé.

<p class="lead mt-6">Un diagramme de séquence rétro-modélisé est <mark>choisi</mark>, pas exhaustif.</p>

<!--
Les outils (IntelliJ Sequence Diagram, plugins) génèrent des séquences exhaustives illisibles.
L'exercice est de faire des choix : quels objets comptent pour la question qu'on se pose ?
-->

---

<span class="kicker">Concepts · Ce que la séquence révèle</span>

# Lire le design dans les flèches

<div class="grid grid-cols-2 gap-8 mt-2">
<div class="box">

### Signal faible : l'objet questionneur

```mermaid {scale: 0.7}
sequenceDiagram
    participant S as Service
    participant C as Compte
    S->>C: getSolde()
    S->>C: getDecouvert()
    S->>C: setSolde(s - m)
```

La règle est dans le service. Le compte n'est qu'un sac de données.

</div>
<div class="box">

### Tell, don't ask

```mermaid {scale: 0.7}
sequenceDiagram
    participant S as Service
    participant C as Compte
    S->>C: debiter(m)
```

On **demande** à l'objet d'agir. La règle vit avec la donnée.

</div>
</div>

---

<span class="kicker">Pratique A · 35 min · en binôme</span>

# ChronoTours, version hexagonale

<span class="timer">35 min · binôme</span>

ChronoTours est devenu une **API REST** (Spring Boot, JPA, architecture hexagonale).

1. Reconstruisez la séquence de `POST /travellers/{id}/jumps`, **chemin nominal** : de la requête HTTP à la sauvegarde. *20 min*
2. Ajoutez le **chemin du refus** avec un `alt` : que devient `JumpRefused` ? Quel code HTTP ? *10 min*
3. Comparez avec la séquence du `Main` console : qu'a **apporté** l'hexagone, qu'a-t-il **coûté** ? *5 min*

<div class="source">Code : github.com/Coda-Dijon/modelisation-poo · branche correction · 01-chronotours/java · point d'entrée : infrastructure/web/JumpController</div>

<!--
Indices si un binôme est bloqué :
- le contrôleur ne fait que traduire : JumpRequest -> JumpInTimeCommand
- le use case JumpInTime orchestre : charger, faire sauter, sauvegarder
- le domaine ne connaît ni Spring, ni JPA
-->

---

<span class="kicker">Pratique A · Une solution</span>

# `POST /travellers/{id}/jumps`

```mermaid {scale: 0.42}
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

<span class="timer">20 min</span>

1. Dessinez la séquence de **« réclamer un objet »** dans **votre** code des Objets Perdus (partie 3). *10 min*
2. Échangez avec un autre binôme et comparez. *10 min*

<div class="box mt-6">

- Qui **pose des questions**, qui **décide** ?
- Où est vérifiée la règle « l'objet s'est évaporé » ?
- Une ligne de vie fait-elle presque tout le travail ?

</div>

---

<span class="kicker">Pratique C · 10 min · concevoir avant de coder</span>

# Et maintenant, dans l'autre sens

L'agence veut une **recharge de chronitons**, possible **uniquement à l'agence** (en 2026).

1. Dessinez la séquence de `POST /travellers/{id}/recharges` **avant** d'écrire la moindre ligne.
2. Listez les **méthodes** et les **classes** que votre diagramme fait apparaître.

<p class="lead mt-6">Chaque flèche que vous dessinez est une méthode que vous venez de <mark>concevoir</mark>, et un objet à qui vous venez de donner une responsabilité.</p>

<!--
Attendu : un nouveau use case RechargeChronitons, une méthode TimeTraveller.recharge(amount)
qui vérifie currentYear() == AGENCY_YEAR (la règle dans le domaine), le même repository.
Le contrôleur peut être un nouveau RechargeController ou une méthode de plus dans TravellerController.
-->

---

<span class="kicker">Conclusion · 10 min</span>

# Classes ou séquence ?

<div class="grid grid-cols-2 gap-8 mt-4">
<div class="box">

### Le diagramme de classes

- la **structure**
- qui **connaît** qui
- vrai pour **tous** les scénarios

</div>
<div class="box">

### Le diagramme de séquence

- la **dynamique**
- qui **appelle** qui, dans quel ordre
- vrai pour **un** scénario

</div>
</div>

<p class="lead mt-8">Votre phrase : <mark>« La prochaine fois que j'arrive sur un code inconnu, je… »</mark></p>

---
layout: section
number: 6
part: Du modèle au code, et retour
---

# Du modèle au code, et retour

Un diagramme qui ne ressemble plus au code ment.

---

<span class="kicker">Connexion · 10 min</span>

# Trouvez les 3 écarts

<div class="grid grid-cols-2 gap-8">
<div>

```mermaid {scale: 0.85}
classDiagram
    class Pension {
        -List~Enclos~ enclos
        +accueillir(Dragon) Enclos
    }
    class Enclos {
        -Element element
        -Dragon occupant
    }
    Pension "1" *-- "1..*" Enclos
    Enclos "1" --> "0..1" Dragon
```

</div>
<div>

```java
public class Pension {
    public List<Enclos> enclos =
            new ArrayList<>();

    public void accueillir(Dragon dragon) {
        ...
    }
}

public class Enclos {
    private Element element;
    private List<Dragon> occupants;

    public Enclos(Element element) { ... }
}
```

</div>
</div>

<!--
Les 3 écarts :
1. enclos est public dans le code, privé dans le modèle
2. accueillir renvoie void au lieu de Enclos
3. un enclos a 0..1 dragon dans le modèle, une liste dans le code
Bonus : le constructeur public d'Enclos permet de créer un enclos hors de la pension (composition non protégée).
Question : lequel a raison, le diagramme ou le code ?
-->

---

<span class="kicker">Concepts · Du diagramme au code</span>

# La table de traduction

| Diagramme | Java |
| --- | --- |
| `A --> "1" B` | `private final B b;` |
| `A --> "0..1" B` | `Optional<B>` en retour |
| `A --> "0..*" B` | `List.copyOf(...)` en retour |
| `A ..> B` | paramètre, **pas** d'attribut |
| `A *-- B` | `A` crée ses `B` |
| `<<record>>` `<<enumeration>>` | `record` `enum` |

<!--
Version complète :
- `-` / `+` / `~` : private / public / sans modificateur (package)
- association de multiplicité 1 : `private final B b;`, non nul, reçu au constructeur
- association 0..1 : attribut nullable, exposé en `Optional<B>`
- association 0..* : `List<B>` interne, renvoyée en `List.copyOf(...)`
- dépendance (pointillés) : B en paramètre ou en variable locale, pas d'attribut
- composition (losange plein) : A crée ses B, constructeur de B package-private
- `<<interface>>` / `<<abstract>>` : `interface` / `abstract class`
- `<<enumeration>>` / `<<record>>` : `enum` / `record`
-->

---

<span class="kicker">Concepts · Generate Code from Usage</span>

# Le code qui utilise, avant le code utilisé

<div class="grid grid-cols-[3fr_2fr] gap-8">
<div>

```java
// Main.java, écrit en premier :
// les classes n'existent pas encore
var bureau = new Bureau("Bureau central", 3, 1);
var miroir = Dimension.instable("Miroir", 7);
var casier = bureau.deposer(
        "Parapluie inversé", miroir, J1);
log.info("→ casier " + casier.numero());
```

</div>
<div>

<div class="steps" style="flex-direction:column;margin-top:0">
<div v-click style="border-left:4px solid var(--line);min-height:0"><span class="t"><ph-pencil-simple-line-duotone /> Écrire l'usage</span></div>
<div v-click style="border-left:4px solid var(--line);border-top:none;min-height:0"><span class="t"><ph-magic-wand-duotone /> Générer</span></div>
<div v-click class="is-key" style="border-left:4px solid var(--line);border-top:none;min-height:0"><span class="t"><ph-check-circle-duotone /> Rouge → vert</span></div>
</div>

</div>
</div>

<!--
1. Écrire Main d'après le scénario et le diagramme.
2. Laisser l'IDE générer les classes et les méthodes manquantes (Alt + Entrée dans IntelliJ, Ctrl + . dans VS Code).
3. Ça compile, le test d'acceptance est rouge.
4. Implémenter jusqu'au vert.

Le diagramme dit quoi. L'usage force à décider comment on l'appelle.
-->

---

<span class="kicker">Concepts · Du code au diagramme</span>

# Rétro-modéliser, c'est choisir

<div class="versus">
<div class="icon-card is-dashed"><ph-robot-duotone /><span class="t">L'outil</span><span class="d">tout, exact, illisible</span></div>
<span class="vs">≠</span>
<div class="icon-card is-key"><ph-question-duotone /><span class="t">Vous</span><span class="d">une question, et ce qui y répond</span></div>
</div>

<div class="steps" style="margin-top:28px">
<div v-click><span class="n">1</span><span class="t">Packages</span></div>
<div v-click><span class="n">2</span><span class="t">Classes</span></div>
<div v-click class="is-key"><span class="n">3</span><span class="t">Analyse</span></div>
</div>

<!--
Ce que génère un outil (IntelliJ, générateurs PlantUML…) : toutes les classes, tous les attributs, tous les getters.
Exact, et illisible.
Ce que vous dessinez : une question (« le domaine dépend-il de Spring ? »), et seulement ce qui y répond.

La démarche :
1. Packages d'abord : qui dépend de qui ? (les import)
2. Puis les classes d'un package : les relations et les méthodes métier
3. Puis l'analyse : SOLID, règle de dépendance, encapsulation
-->

---

<span class="kicker">Concepts · Garder modèle et code alignés</span>

# Un diagramme vivant

<div class="icon-cards c3" style="margin-top:12px">
<div class="icon-card"><ph-file-code-duotone /><span class="t">Diagram as code</span><span class="d">même pull request</span></div>
<div class="icon-card"><ph-funnel-duotone /><span class="t">Peu de diagrammes</span><span class="d">donc toujours vrais</span></div>
<div class="icon-card is-key"><ph-heartbeat-duotone /><span class="t">Fitness functions</span><span class="d">le build casse</span></div>
</div>

```java
@ArchTest
static final ArchRule le_coeur_ignore_les_frameworks = noClasses()
        .that().resideInAnyPackage("chrono.domain..", "chrono.application..")
        .should().dependOnClassesThat().resideInAnyPackage(
                "org.springframework..", "jakarta..", "org.mapstruct..");
```

<div class="source">ChronoTours hexagonal · HexagonalArchitectureTest, avec ArchUnit</div>

<!--
- Diagram as code : le .md Mermaid vit à côté du code et change dans la même pull request.
- Peu de diagrammes, bien choisis : moins il y en a, plus ils restent vrais.
- Fitness functions : un test qui fait échouer le build si le code s'éloigne de l'architecture voulue.
  Ici avec ArchUnit : le domaine et l'application n'ont pas le droit de dépendre de Spring, Jakarta ou MapStruct.
-->

---

<span class="kicker">Pratique A · 20 min · en binôme · exercices/06-dragon-pension</span>

# Dragon Pension

<div class="grid grid-cols-[3fr_2fr] gap-6">
<div>

```mermaid {scale: 0.55}
classDiagram
    class Pension {
        -String nom
        +construireEnclos(Element) Enclos
        +accueillir(Dragon) Enclos
        +enclosLibres() List~Enclos~
    }
    class Enclos {
        -Element element
        +estLibre() boolean
        +occupant() Optional~Dragon~
    }
    class Dragon {
        <<record>>
        +String nom
        +Espece espece
    }
    class Element {
        <<enumeration>>
        FEU
        GLACE
        FOUDRE
    }
    class Soin {
        <<interface>>
        +appliquer(Dragon)
    }
    Pension "1" *-- "0..*" Enclos
    Enclos "1" --> "0..1" Dragon
    Enclos --> Element
    Soigneur ..> Dragon : soigne
    Soigneur ..> Soin : applique
    Soin <|.. BainDeLave
    Soin <|.. Polissage
```

</div>
<div>

<div class="hero-icon" style="margin-top:0;flex-direction:column;align-items:flex-start;gap:16px">
<ph-fire-duotone />
<p>Traduisez, <mark>fidèlement</mark>.</p>
</div>

<div class="tags">
  <span>15 min code</span>
  <span>5 min relecture</span>
</div>

</div>
</div>

<!--
1. Traduisez ce diagramme en Java, fidèlement. 15 min.
2. Échangez avec un binôme : il vérifie chaque flèche et chaque multiplicité avec la table de traduction. 5 min.

Pièges : la composition, le 0..1, la dépendance du soigneur, les listes renvoyées.

Points de contrôle :
- Enclos a un constructeur package-private, seule Pension.construireEnclos() le crée
- occupant() renvoie `Optional<Dragon>`, l'attribut interne est nullable
- Soigneur n'a pas d'attribut Dragon ni Soin : soigner(Dragon, Soin) en paramètres
- enclosLibres() renvoie une liste non modifiable
-->

---

<span class="kicker">Pratique B · 40 min · en binôme</span>

# Du code au diagramme : ChronoTours hexagonal

<div class="steps">
<div v-click><span class="n">10 min</span><ph-package-duotone /><span class="t">Packages</span><span class="d">le sens des dépendances</span></div>
<div v-click><span class="n">15 min</span><ph-tree-structure-duotone /><span class="t">Classes</span><span class="d"><code>domain</code> et <code>application</code></span></div>
<div v-click class="is-key"><span class="n">15 min</span><ph-magnifying-glass-duotone /><span class="t">Analyse</span><span class="d">facile ? coûteux ?</span></div>
</div>

<div class="source">Code : github.com/Coda-Dijon/modelisation-poo · branche correction · 01-chronotours/java/src/main/java/chrono</div>

<!--
1. Diagramme de packages : domain, application, infrastructure.*, et le sens des dépendances. 10 min
2. Diagramme de classes du domain et de l'application : relations, multiplicités, méthodes métier. 15 min
3. Analyse du design. 15 min
   - la règle « les dépendances pointent vers le domaine » est-elle respectée ?
   - pourquoi un TimeTravellerSnapshot ? Qu'est-ce qu'il protège ?
   - TravellerRepository : quel principe SOLID ? Qui l'implémente, où ?
   - TimeMachineType : quel pattern ?
   - qu'est-ce que ce design rend facile ? coûteux ?
-->

---

<span class="kicker">Pratique B · Une solution</span>

# Les dépendances pointent vers le centre

```mermaid {scale: 1.2}
flowchart LR
    web["infrastructure.web<br/>JumpController, ApiExceptionHandler"]
    persistence["infrastructure.persistence<br/>JpaTravellerRepository, TravellerEntity"]
    config["infrastructure.config<br/>UseCaseConfiguration"]
    application["application<br/>use cases, port TravellerRepository, commands, DTO"]
    domain["domain<br/>TimeTraveller, TimeMachine, TimeMachineType"]
    web --> application
    web --> domain
    persistence --> application
    persistence --> domain
    config --> application
    application --> domain
```

<!--
- Aucune flèche ne sort du domaine : il ne connaît ni Spring, ni JPA (vérifié par ArchUnit)
- TravellerRepository est un port défini par l'application, implémenté par l'infrastructure : DIP + Adapter
- Snapshot : permet de persister et de reconstruire un voyageur sans setters, donc sans casser l'encapsulation
- TimeMachineType : Factory
- Facile : changer de base, ajouter une interface CLI. Coûteux : plus de fichiers et d'indirections pour un petit domaine
-->

---
layout: statement
part: Conclusion du module
---

<span class="kicker">Conclusion du module · 20 min</span>

# Avant CinéCoda, on fait le point

---

<span class="kicker">Synthèse personnelle · 5 min</span>

# Dans vos mots

<div class="icon-cards c3">
<div class="icon-card"><ph-star-duotone /><span class="t">1 chose</span><span class="d">que vous retenez</span></div>
<div class="icon-card"><ph-map-pin-duotone /><span class="t">1 situation</span><span class="d">où l'appliquer</span></div>
<div class="icon-card is-key"><ph-question-duotone /><span class="t">1 question</span><span class="d">qu'il vous reste</span></div>
</div>

<!--
Avant de regarder le résumé, chacun note sur papier :
1. La chose la plus importante qu'il retient
2. Une situation concrète où il va l'appliquer
3. Une question qu'il lui reste
Recueillir les questions restantes : elles servent de FAQ avant l'évaluation.
-->

---

<span class="kicker">Retour sur le quiz de positionnement</span>

# Les réponses

| # | Réponse |
| --- | --- |
| 1 | **Non** : ce qui sert la discussion |
| 2 | **Composition** : `B` n'existe pas sans `A` |
| 3 | **Polymorphisme**, au service de l'OCP |
| 4 | Abstraite : **état commun**. Interface : **contrat** |
| 5 | **Qui appelle qui**, pour **un** scénario |
| 6 | **Composer** les variations qui se combinent |

<!--
1. Un diagramme doit-il décrire toutes les classes ? Non. Seulement ce qui sert la discussion (mode esquisse).
2. Losange plein entre A et B ? Composition : B n'existe pas sans A.
3. Nouveau type de billet sans modifier le code ? Polymorphisme, au service de l'OCP.
4. Classe abstraite ou interface ? Abstraite : état commun + comportement imposé. Interface : contrat seul.
5. À quoi sert un diagramme de séquence ? Montrer qui appelle qui, dans quel ordre, pour un scénario.
6. Composition plutôt qu'héritage ? Hériter pour un « est un » stable, composer des variations qui se combinent.
-->

---

<span class="kicker">La carte du module</span>

# Ce qu'on a vu

```mermaid {scale: 0.75}
mindmap
  root((Concevoir avant de coder))
    Modéliser
      Esquisse, pas plan
      Mermaid
    Piliers objet
      Encapsulation
      Abstraction
      Polymorphisme
      Composition vs héritage
    Classes
      Responsabilités
      Relations
      Multiplicités
    Séquence
      Rétro-ingénierie
      Tell, don't ask
    Évoluer
      SOLID
      Strategy, Factory, Adapter
    Modèle et code
      Traduction
      Rétro-modélisation
      Fitness functions
```

---

<span class="kicker">Pour aller plus loin</span>

# Ressources

<div class="icon-cards c3">
<div class="icon-card"><ph-book-duotone /><span class="t">UML Distilled</span><span class="d">Martin Fowler</span></div>
<div class="icon-card"><ph-book-duotone /><span class="t">Applying UML and Patterns</span><span class="d">Craig Larman</span></div>
<div class="icon-card"><ph-book-duotone /><span class="t">Head First Design Patterns</span><span class="d">Freeman, Robson</span></div>
<div class="icon-card"><ph-book-duotone /><span class="t">Refactoring</span><span class="d">Martin Fowler</span></div>
<div class="icon-card"><ph-book-duotone /><span class="t">Domain-Driven Design</span><span class="d">Eric Evans</span></div>
<div class="icon-card is-key"><ph-globe-duotone /><span class="t">refactoring.guru</span><span class="d">mermaid.js.org</span></div>
</div>

<!--
- UML Distilled, Martin Fowler : le petit livre qui suffit pour UML
- Applying UML and Patterns, Craig Larman : les responsabilités et GRASP
- Head First Design Patterns, Freeman et Robson : les patterns, en douceur
- Refactoring, Martin Fowler : faire évoluer un modèle par petits pas
- Domain-Driven Design, Eric Evans : l'Ubiquitous Language et la modélisation métier
- refactoring.guru : patterns et code smells illustrés
- mermaid.js.org : la syntaxe de tous les diagrammes

Mot du crafter : le meilleur diagramme que vous dessinerez sera probablement fait au feutre,
en 5 minutes, pendant une discussion avec un collègue, puis pris en photo.
Le but n'est pas de faire de l'UML, c'est de penser ensemble avant de coder.
-->

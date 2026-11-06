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

```mermaid {scale: 0.8}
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
    public List<Enclos> enclos = new ArrayList<>();

    public void accueillir(Dragon dragon) { ... }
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

| Sur le diagramme | En Java |
| --- | --- |
| `-` / `+` / `~` | `private` / `public` / sans modificateur (package) |
| `A --> "1" B` | `private final B b;`, non nul, reçu au constructeur |
| `A --> "0..1" B` | attribut nullable, exposé en `Optional<B>` |
| `A --> "0..*" B` | `List<B>` interne, renvoyée en `List.copyOf(...)` |
| `A ..> B` | `B` en paramètre ou en variable locale, **pas** d'attribut |
| `A *-- B` | `A` **crée** ses `B`, constructeur de `B` package-private |
| `<<interface>>` / `<<abstract>>` | `interface` / `abstract class` |
| `<<enumeration>>` / `<<record>>` | `enum` / `record` |

---

<span class="kicker">Concepts · Generate Code from Usage</span>

# Écrire le code qui utilise, avant le code utilisé

<div class="grid grid-cols-2 gap-8">
<div>

```java
// Main.java, écrit en premier,
// les classes n'existent pas encore
var bureau = new Bureau("Bureau central", 3, 1);
var miroir = Dimension.instable("Dimension Miroir", 7);
var casier = bureau.deposer("Parapluie inversé",
        miroir, J1);
log.info("→ casier " + casier.numero());
log.info(bureau.casiersLibres(J1) + " casiers libres");
```

</div>
<div>

1. Écrire `Main` d'après le **scénario** et le **diagramme**.
2. Laisser l'IDE **générer** les classes et les méthodes manquantes (`Alt + Entrée`, `Ctrl + .`).
3. Ça compile, le test d'acceptance est **rouge**.
4. Implémenter jusqu'au **vert**.

</div>
</div>

<p class="lead mt-6">Le diagramme dit <strong>quoi</strong>. L'usage force à décider <mark>comment on l'appelle</mark>.</p>

---

<span class="kicker">Concepts · Du code au diagramme</span>

# Rétro-modéliser, c'est choisir

<div class="grid grid-cols-2 gap-8 mt-2">
<div class="box">

### Ce que génère un outil

IntelliJ, générateurs PlantUML… : **toutes** les classes, **tous** les attributs, **tous** les getters. Exact, et illisible.

</div>
<div class="box box--accent">

### Ce que vous dessinez

Une **question** (« le domaine dépend-il de Spring ? »), et seulement ce qui y répond.

</div>
</div>

<div class="mt-6">

1. **Packages d'abord** : qui dépend de qui ? (les `import`)
2. **Puis les classes** d'un package : les relations et les méthodes métier
3. **Puis l'analyse** : SOLID, règle de dépendance, encapsulation

</div>

---

<span class="kicker">Concepts · Garder modèle et code alignés</span>

# Un diagramme vivant

- **Diagram as code** : le `.md` Mermaid vit **à côté** du code et change dans la **même** pull request.
- **Peu de diagrammes, bien choisis** : moins il y en a, plus ils restent vrais.
- **Fitness functions** : un test qui fait **échouer le build** si le code s'éloigne de l'architecture voulue.

```java
@ArchTest
static final ArchRule le_coeur_ignore_les_frameworks = noClasses()
        .that().resideInAnyPackage("chrono.domain..", "chrono.application..")
        .should().dependOnClassesThat().resideInAnyPackage(
                "org.springframework..", "jakarta..", "org.mapstruct..");
```

<div class="source">ChronoTours hexagonal · HexagonalArchitectureTest, avec ArchUnit</div>

---

<span class="kicker">Pratique A · 20 min · en binôme · exercices/06-dragon-pension</span>

# Du diagramme au code : Dragon Pension

<div class="grid grid-cols-2 gap-6">
<div>

```mermaid {scale: 0.5}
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

<span class="timer">15 min de code · 5 min de relecture</span>

1. Traduisez ce diagramme en Java, **fidèlement**.
2. Échangez avec un binôme : il vérifie chaque flèche et chaque multiplicité avec la **table de traduction**.

<p class="mt-4">Pièges : la composition, le <code>0..1</code>, la dépendance du soigneur, les listes renvoyées.</p>

</div>
</div>

<!--
Points de contrôle :
- Enclos a un constructeur package-private, seule Pension.construireEnclos() le crée
- occupant() renvoie Optional<Dragon>, l'attribut interne est nullable
- Soigneur n'a pas d'attribut Dragon ni Soin : soigner(Dragon, Soin) en paramètres
- enclosLibres() renvoie une liste non modifiable
-->

---

<span class="kicker">Pratique B · 40 min · en binôme</span>

# Du code au diagramme : ChronoTours hexagonal

<span class="timer">40 min · binôme</span>

1. **Diagramme de packages** : `domain`, `application`, `infrastructure.*`, et le **sens** des dépendances. *10 min*
2. **Diagramme de classes** du `domain` et de l'`application` : relations, multiplicités, méthodes métier. *15 min*
3. **Analyse du design** *15 min* :
   - la règle « les dépendances pointent vers le domaine » est-elle respectée ?
   - pourquoi un `TimeTravellerSnapshot` ? Qu'est-ce qu'il protège ?
   - `TravellerRepository` : quel principe SOLID ? Qui l'implémente, où ?
   - `TimeMachineType` : quel pattern ?
   - qu'est-ce que ce design rend **facile** ? **coûteux** ?

<div class="source">Code : github.com/Coda-Dijon/modelisation-poo · branche correction · 01-chronotours/java/src/main/java/chrono</div>

---

<span class="kicker">Pratique B · Une solution</span>

# Les dépendances pointent vers le centre

```mermaid {scale: 0.85}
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

Avant de regarder le résumé, notez :

1. La chose la plus importante que vous retenez
2. Une situation concrète où vous allez l'appliquer
3. Une question qu'il vous reste

---

<span class="kicker">Retour sur le quiz de positionnement</span>

# Les réponses

| # | Question | Réponse |
| --- | --- | --- |
| 1 | Un diagramme doit-il décrire toutes les classes ? | **Non.** Seulement ce qui sert la discussion (mode esquisse) |
| 2 | Losange plein entre `A` et `B` ? | **Composition** : `B` n'existe pas sans `A` |
| 3 | Nouveau type de billet sans modifier le code ? | **Polymorphisme**, au service de l'OCP |
| 4 | Classe abstraite ou interface ? | Abstraite : **état commun** + comportement imposé. Interface : **contrat** seul |
| 5 | À quoi sert un diagramme de séquence ? | Montrer **qui appelle qui**, dans quel ordre, pour **un** scénario |
| 6 | Composition plutôt qu'héritage ? | Hériter pour un « est un » stable, **composer** des variations qui se combinent |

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

- **UML Distilled**, Martin Fowler : le petit livre qui suffit pour UML
- **Applying UML and Patterns**, Craig Larman : les responsabilités et GRASP
- **Head First Design Patterns**, Freeman et Robson : les patterns, en douceur
- **Refactoring**, Martin Fowler : faire évoluer un modèle par petits pas
- **Domain-Driven Design**, Eric Evans : l'Ubiquitous Language et la modélisation métier
- **refactoring.guru** : patterns et code smells illustrés
- **mermaid.js.org** : la syntaxe de tous les diagrammes

<!--
Mot du crafter : le meilleur diagramme que vous dessinerez sera probablement fait au feutre,
en 5 minutes, pendant une discussion avec un collègue, puis pris en photo.
Le but n'est pas de faire de l'UML, c'est de penser ensemble avant de coder.
-->

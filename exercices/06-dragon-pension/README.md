# Dragon Pension

> **Langage :** Java (sans framework)
>
> **Durée :** 20 min, en binôme (15 min de code, 5 min de relecture croisée)
>
> **Objectif :** traduire un diagramme de classes en Java, **fidèlement**.

## 1. Le contexte

**Dragon Pension** garde les dragons pendant les vacances de leurs maîtres. L'architecte a dessiné le modèle ci-dessous. À vous de le coder **tel qu'il est dessiné** : ni plus, ni moins.

```mermaid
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

## 2. Ce qui vous est demandé

1. **Traduisez** le diagramme en Java dans `java/src/main/java/pension`. *15 min*
   - Le code doit compiler : `mvn compile`.
   - Quand le diagramme ne dit rien (le corps de `appliquer`, le détail d'`Espece`), faites le minimum et **n'inventez pas** de règle.
2. **Échangez** avec un autre binôme. Il vérifie votre code avec la **table de traduction** ci-dessous, flèche par flèche, multiplicité par multiplicité. *5 min*

## 3. La table de traduction

| Sur le diagramme | En Java |
| --- | --- |
| `-` / `+` / `~` | `private` / `public` / sans modificateur (package) |
| `A --> "1" B` | `private final B b;`, non nul, reçu au constructeur |
| `A --> "0..1" B` | attribut nullable, exposé en `Optional<B>` |
| `A --> "0..*" B` | `List<B>` interne, renvoyée non modifiable |
| `A ..> B` | `B` en paramètre ou en variable locale, **pas** d'attribut |
| `A *-- B` | `A` **crée** ses `B`, constructeur de `B` package-private |
| `<<interface>>` / `<<abstract>>` | `interface` / `abstract class` |
| `<<enumeration>>` / `<<record>>` | `enum` / `record` |

## 4. La grille de relecture

| # | Question | Oui / Non |
| --- | --- | --- |
| 1 | Peut-on créer un `Enclos` sans passer par la `Pension` ? | |
| 2 | `occupant()` peut-il renvoyer `null` ? | |
| 3 | Le `Soigneur` a-t-il des attributs ? | |
| 4 | Peut-on vider la pension depuis l'extérieur avec `enclosLibres().clear()` ? | |
| 5 | Une méthode, un attribut ou une règle absents du diagramme ont-ils été ajoutés ? | |

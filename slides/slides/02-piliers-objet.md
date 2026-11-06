---
layout: section
number: 2
part: Les piliers objet
---

# Les piliers objet

On code d'abord, on met des mots dessus ensuite.

---

<span class="kicker">Connexion · 10 min</span>

# « Objet », ça vous évoque quoi ?

> **3 mots** chacun, puis mise en commun.

<p class="lead mt-8">Et une question pour lancer le débat :</p>

<div class="box box--accent mt-4">
<p>Une classe qui n'a que des attributs privés, des getters et des setters : <strong>est-ce de l'objet ?</strong></p>
</div>

<!--
Ne pas trancher maintenant. On y revient au débrief avec setChronitons().
Réponse attendue en fin de partie : non, c'est une structure de données déguisée.
Un objet protège des règles et a un comportement.
-->

---
layout: statement
---

<span class="kicker">Pratique · 1h · en binôme</span>

# ChronoTours, l'agence de voyage dans le temps

Un client qui croise son propre passé risque de **détruire l'univers**.

---

<span class="kicker">Pratique · ChronoTours</span>

# La mission

<span class="timer">1h · binôme · Java sans framework</span>

| Étape | Durée | Livrable |
| --- | --- | --- |
| Relever le vocabulaire (noms, verbes) | 10 min | Une liste |
| Dessiner un diagramme de classes | 15 min | Papier ou Mermaid |
| Coder le modèle et le `Main` du scénario | 30 min | Du Java |
| Faire passer le test d'acceptance | 5 min | `mvn test` au vert |

<p class="mt-6"><strong>Aucune notion de POO n'est imposée.</strong> Modélisez comme il vous semble juste, et soyez prêts à défendre vos choix.</p>

<div class="source">Énoncé : github.com/Coda-Dijon/modelisation-poo · branche main · 01-chronotours</div>

<!--
Circuler, poser des questions plutôt que donner la solution :
1. Qui sait combien coûte un saut : le voyageur ou la machine ?
2. Si demain on achète une 4e machine, quels fichiers devez-vous modifier ?
3. Depuis Main, pouvez-vous donner -50 chronitons à Marty ? Et effacer une année de son carnet ?
4. Après un saut refusé, Marty a-t-il perdu des chronitons ? Prouvez-le.
-->

---

<span class="kicker">Débrief · 30 min</span>

# Montrez-nous votre modèle

2 ou 3 binômes présentent leur diagramme. Pour chacun :

1. Combien de classes ? Lesquelles ont un **comportement** ?
2. Où sont vérifiées les **règles** (avant 1885, paradoxe, portée, réserve) ?
3. Pour ajouter une 4ᵉ machine, combien de fichiers **existants** faut-il modifier ?

<!--
Ce qu'on s'attend à voir émerger, et ce dont on parle alors :
- une classe par machine avec cost() : héritage et polymorphisme
- if (machine.equals("Cabine")) ... : chaque nouvelle machine modifie ce if
- setChronitons() public : encapsulation, qui empêche une réserve négative ?
- règles vérifiées dans Main : où doit vivre une règle métier
- année actuelle ET carnet stockés : redondance, désynchronisation
- classe Agence vide : une classe doit avoir un comportement
- chronitons débités avant de vérifier la portée : vérifier d'abord, modifier ensuite
-->

---

<span class="kicker">Concepts · Encapsulation</span>

# Une règle vit dans l'objet qui détient l'information

<div class="code-duo">
<div>
<span class="code-duo__label">Ce qu'on voit souvent</span>

```java
// Main.java
if (marty.getChronitons() >= cost) {
    marty.setChronitons(marty.getChronitons() - cost);
    marty.getJourney().add(1955);
}
// rien n'empêche :
marty.setChronitons(-50);
```

</div>
<div>
<span class="code-duo__label">L'objet protège sa règle</span>

```java
public void jumpTo(int targetYear, TimeMachine machine) {
    // Vérifier d'abord : un refus ne change rien
    checkTargetYear(targetYear);
    machine.checkRange(distanceTo(targetYear));
    int cost = quote(machine, targetYear);
    checkChronitons(cost);
    // Modifier ensuite
    chronitons -= cost;
    journey.add(targetYear);
}
```

</div>
</div>

Pas de setter. `journey()` renvoie une **copie non modifiable** : `Main` ne peut pas réécrire l'histoire.

---

<span class="kicker">Concepts · Abstraction et polymorphisme</span>

# Chaque machine connaît sa règle

<div class="grid grid-cols-2 gap-8">
<div>

```java
public abstract class TimeMachine {
    private final String name;

    public abstract int cost(int years);

    // Par défaut : portée illimitée
    public void checkRange(int years) { }
}

public class Cabin extends TimeMachine {
    @Override
    public int cost(int years) { return years; }

    @Override
    public void checkRange(int years) {
        if (years > 100) throw new JumpRefused("...");
    }
}
```

</div>
<div>

- **Abstraction** : le voyageur ne connaît que `TimeMachine`, pas la Cabine.
- **Polymorphisme** : `machine.cost(years)` exécute la règle de la machine réelle, **sans `if` ni `instanceof`**.
- **Classe abstraite** ici, car il y a un **état commun** (le nom) et un comportement par défaut.
- Une **interface** aurait suffi s'il n'y avait qu'un contrat de comportement.

</div>
</div>

---

<span class="kicker">Concepts · Le corrigé, une solution parmi d'autres</span>

# Le modèle de référence

```mermaid {scale: 0.55}
classDiagram
    class TimeTraveller {
        +AGENCY_YEAR$ int = 2026
        +INVENTION_YEAR$ int = 1885
        -String name
        -int chronitons
        -List~Integer~ journey
        +currentYear() int
        +journey() List~Integer~
        +quote(TimeMachine, targetYear) int
        +jumpTo(targetYear, TimeMachine)
    }
    class TimeMachine {
        <<abstract>>
        -String name
        +cost(years)* int
        +checkRange(years)
    }
    TimeTraveller ..> TimeMachine : utilise pour sauter
    TimeMachine <|-- Cabin
    TimeMachine <|-- DeLorean
    TimeMachine <|-- Portal
    TimeTraveller ..> JumpRefused : lève
```

<div class="source">Corrigé : github.com/Coda-Dijon/modelisation-poo · branche correction · 01-chronotours/correction</div>

<!--
Points à souligner :
- dépendance (pointillés) et pas association : le voyageur ne possède pas de machine, il l'utilise le temps d'un saut
- pas d'attribut "année actuelle" : c'est la dernière année du carnet
- pas de classe Agence : rien dans le scénario ne la sollicite
-->

---

<span class="kicker">Concepts · Composition vs héritage</span>

# Et si l'agence achetait une Cabine-Portail ?

Portée limitée à 100 ans **comme la Cabine**, 2 chronitons par année **comme le Portail**.

<div class="grid grid-cols-2 gap-8 mt-4">
<div>

```mermaid {scale: 0.75}
classDiagram
    TimeMachine <|-- Cabin
    TimeMachine <|-- Portal
    TimeMachine <|-- DeLorean
    Cabin <|-- CabinPortal
    Portal <|-- CabinPortal
    TimeMachine <|-- LimitedDeLorean
```

</div>
<div>

- Java n'a pas d'héritage multiple : on **copie** une des deux règles.
- 3 règles de coût × 2 règles de portée = **6 classes**. Ajoutez la règle « années bissextiles » : 12.
- L'héritage fige des **combinaisons**. Ici, ce qui varie, ce sont des **règles indépendantes**.

</div>
</div>

---

<span class="kicker">Concepts · Composition vs héritage</span>

# Composer des règles plutôt qu'hériter

<div class="grid grid-cols-2 gap-8">
<div>

```java
public interface CostRule { int cost(int years); }
public interface RangeRule { void check(int years); }

public final class TimeMachine {
    private final String name;
    private final CostRule costRule;
    private final RangeRule rangeRule;

    public int cost(int years) {
        return costRule.cost(years);
    }
}

var cabinPortal = new TimeMachine("Cabine-Portail",
        new PerYear(2), new MaxRange(100));
```

</div>
<div>

```mermaid {scale: 0.75}
classDiagram
    class TimeMachine
    class CostRule {
        <<interface>>
        +cost(years) int
    }
    class RangeRule {
        <<interface>>
        +check(years)
    }
    TimeMachine --> "1" CostRule
    TimeMachine --> "1" RangeRule
    CostRule <|.. PerYear
    CostRule <|.. Fixed
    RangeRule <|.. MaxRange
    RangeRule <|.. Unlimited
```

</div>
</div>

Une nouvelle combinaison = **un nouvel assemblage**, pas une nouvelle classe.

<!--
Nuance de crafter : pour 3 machines, l'héritage du corrigé est parfaitement raisonnable.
La composition devient rentable quand les variations se combinent. Ne pas sur-concevoir.
C'est aussi un avant-goût du pattern Strategy (partie 5).
-->

---

<span class="kicker">Concepts · En résumé</span>

# Les 4 piliers, en une phrase chacun

| Pilier | En une phrase | Dans ChronoTours |
| --- | --- | --- |
| **Encapsulation** | L'objet protège ses règles et son état | Pas de `setChronitons()` |
| **Abstraction** | On manipule un concept, pas ses détails | Le voyageur ne connaît que `TimeMachine` |
| **Polymorphisme** | Un même appel, un comportement par type | `machine.cost(years)` |
| **Héritage ou composition** | « Est un » stable → héritage. Variations qui se combinent → composition | `Cabin extends TimeMachine` · `CostRule` |

---

<span class="kicker">Conclusion · 5 min</span>

# À vous

<div class="box box--accent mt-6">
<p>Complétez : <strong>« Une classe doit avoir… »</strong></p>
</div>

<p class="lead mt-8">Et revenons à la question du début : une classe avec seulement des getters et des setters, est-ce de l'objet ?</p>

<!--
Réponse attendue : non. C'est une structure de données. Un objet a un comportement et protège ses invariants
(Tell, don't ask). C'est ce qu'on appelle un modèle anémique quand tout le modèle est fait comme ça.
-->

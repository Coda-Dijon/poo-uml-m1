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

<div class="hero-icon">
<ph-cube-duotone />
<p v-click>Que des attributs privés, des getters et des setters : <mark>est-ce de l'objet ?</mark></p>
</div>

<!--
D'abord : 3 mots chacun sur "objet", puis mise en commun au tableau.

Ensuite, la question à l'écran pour lancer le débat.
Ne pas trancher maintenant. On y revient au débrief avec setChronitons().
Réponse attendue en fin de partie : non, c'est une structure de données déguisée.
Un objet protège des règles et a un comportement.
-->

---
layout: statement
---

<span class="kicker">Pratique · 1h · en binôme</span>

# ChronoTours, l'agence de voyage dans le temps

<div class="hero-icon">
<ph-clock-counter-clockwise-duotone />
<p>Croiser son propre passé peut <mark>détruire l'univers</mark>.</p>
</div>

<!--
Pitch : ChronoTours vend des sauts dans le temps. Trois machines (Cabine, DeLorean, Portail),
chacune avec sa règle de coût et de portée, payées en chronitons.
Les règles : pas avant 1885 (invention de la machine), pas de paradoxe (revenir à une année déjà visitée),
portée de la machine, réserve de chronitons suffisante.
-->

---

<span class="kicker">Pratique · ChronoTours · 1h · binôme</span>

# La mission

<div class="steps">
<div v-click><span class="n">10 min</span><ph-text-aa-duotone /><span class="t">Vocabulaire</span><span class="d">noms et verbes</span></div>
<div v-click><span class="n">15 min</span><ph-tree-structure-duotone /><span class="t">Diagramme</span><span class="d">papier ou Mermaid</span></div>
<div v-click><span class="n">30 min</span><ph-code-duotone /><span class="t">Code</span><span class="d">modèle + <code>Main</code></span></div>
<div v-click class="is-key"><span class="n">5 min</span><ph-check-circle-duotone /><span class="t">Vert</span><span class="d"><code>mvn test</code></span></div>
</div>

<p v-click class="punch">Aucune notion imposée. Défendez vos choix.</p>

<div class="source">Énoncé : poo-uml-m1 · exercices/02-chronotours</div>

<!--
Java sans framework. Aucune notion de POO n'est imposée : ils modélisent comme il leur semble juste.
Le test d'acceptance compare la sortie de Main au fichier approved.

Circuler, poser des questions plutôt que donner la solution :
1. Qui sait combien coûte un saut : le voyageur ou la machine ?
2. Si demain on achète une 4e machine, quels fichiers devez-vous modifier ?
3. Depuis Main, pouvez-vous donner -50 chronitons à Marty ? Et effacer une année de son carnet ?
4. Après un saut refusé, Marty a-t-il perdu des chronitons ? Prouvez-le.
-->

---

<span class="kicker">Débrief · 30 min</span>

# Montrez-nous votre modèle

<div class="icon-cards c3">
<div class="icon-card"><ph-hash-duotone /><span class="t">Combien de classes ?</span><span class="d">lesquelles agissent ?</span></div>
<div class="icon-card"><ph-shield-check-duotone /><span class="t">Où sont les règles ?</span><span class="d">1885, paradoxe, portée, réserve</span></div>
<div class="icon-card is-key"><ph-plus-circle-duotone /><span class="t">Une 4ᵉ machine ?</span><span class="d">combien de fichiers modifiés ?</span></div>
</div>

<!--
2 ou 3 binômes présentent leur diagramme. Pour chacun :
1. Combien de classes ? Lesquelles ont un comportement ?
2. Où sont vérifiées les règles (avant 1885, paradoxe, portée, réserve) ?
3. Pour ajouter une 4e machine, combien de fichiers existants faut-il modifier ?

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

# La règle vit dans l'objet qui sait

<div class="code-duo">
<div>
<span class="code-duo__label"><ph-x-circle-duotone /> Ce qu'on voit souvent</span>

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
<span class="code-duo__label"><ph-check-circle-duotone /> L'objet protège sa règle</span>

```java
public void jumpTo(int year, TimeMachine machine) {
    checkTargetYear(year);
    machine.checkRange(distanceTo(year));
    int cost = quote(machine, year);
    checkChronitons(cost);

    chronitons -= cost;
    journey.add(year);
}
```

</div>
</div>

<!--
À gauche : la règle est dans Main, et rien n'empêche de la contourner (setChronitons(-50)).
À droite : la règle est dans TimeTraveller, qui détient l'information.
- Vérifier d'abord, modifier ensuite : un refus ne change rien à l'état.
- Pas de setter.
- journey() renvoie une copie non modifiable : Main ne peut pas réécrire l'histoire.
-->

---

<span class="kicker">Concepts · Abstraction et polymorphisme</span>

# Chaque machine connaît sa règle

<div class="grid grid-cols-[3fr_2fr] gap-10">
<div>

```java
public abstract class TimeMachine {
    private final String name;

    public abstract int cost(int years);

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

<p class="punch" style="margin-top:0"><code>machine.cost(years)</code></p>
<p class="punch">Sans <code>if</code>.<br/>Sans <code>instanceof</code>.</p>

</div>
</div>

<!--
- Abstraction : le voyageur ne connaît que TimeMachine, pas la Cabine.
- Polymorphisme : machine.cost(years) exécute la règle de la machine réelle, sans if ni instanceof.
- Classe abstraite ici, car il y a un état commun (le nom) et un comportement par défaut
  (checkRange vide = portée illimitée).
- Une interface aurait suffi s'il n'y avait qu'un contrat de comportement.
-->

---

<span class="kicker">Concepts · Le corrigé, une solution parmi d'autres</span>

# Le modèle de référence

```mermaid {scale: 0.58}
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

# Et une Cabine-Portail ?

<div class="grid grid-cols-2 gap-8 mt-4">
<div>

```mermaid {scale: 0.8}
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

<div class="big-word">3 × 2 = 6</div>
<p class="punch">classes. Une règle de plus : <mark>12</mark>.</p>

</div>
</div>

<!--
La Cabine-Portail : portée limitée à 100 ans comme la Cabine, 2 chronitons par année comme le Portail.

- Java n'a pas d'héritage multiple : on copie une des deux règles.
- 3 règles de coût × 2 règles de portée = 6 classes. Ajoutez la règle « années bissextiles » : 12.
- L'héritage fige des combinaisons. Ici, ce qui varie, ce sont des règles indépendantes.
-->

---

<span class="kicker">Concepts · Composition vs héritage</span>

# Composer des règles plutôt qu'hériter

<div class="grid grid-cols-2 gap-8">
<div>

```java
public final class TimeMachine {
    private final String name;
    private final CostRule costRule;
    private final RangeRule rangeRule;

    public int cost(int years) {
        return costRule.cost(years);
    }
}

var cabinPortal = new TimeMachine(
        "Cabine-Portail",
        new PerYear(2), new MaxRange(100));
```

</div>
<div>

```mermaid {scale: 0.8}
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

<!--
CostRule et RangeRule sont deux interfaces à une méthode :
  public interface CostRule { int cost(int years); }
  public interface RangeRule { void check(int years); }

Une nouvelle combinaison = un nouvel assemblage, pas une nouvelle classe.

Nuance de crafter : pour 3 machines, l'héritage du corrigé est parfaitement raisonnable.
La composition devient rentable quand les variations se combinent. Ne pas sur-concevoir.
C'est aussi un avant-goût du pattern Strategy (partie 5).
-->

---

<span class="kicker">Concepts · En résumé</span>

# Les 4 piliers

<div class="icon-cards c4">
<div class="icon-card"><ph-lock-key-duotone /><span class="t">Encapsulation</span><span class="d">pas de <code>setChronitons()</code></span></div>
<div class="icon-card"><ph-mask-happy-duotone /><span class="t">Abstraction</span><span class="d">on ne connaît que <code>TimeMachine</code></span></div>
<div class="icon-card"><ph-shapes-duotone /><span class="t">Polymorphisme</span><span class="d"><code>machine.cost(years)</code></span></div>
<div class="icon-card is-key"><ph-puzzle-piece-duotone /><span class="t">Composer</span><span class="d">plutôt qu'hériter, quand ça se combine</span></div>
</div>

<!--
Une phrase chacun :
- Encapsulation : l'objet protège ses règles et son état.
- Abstraction : on manipule un concept, pas ses détails.
- Polymorphisme : un même appel, un comportement par type.
- Héritage ou composition : « est un » stable → héritage. Variations qui se combinent → composition
  (Cabin extends TimeMachine, ou CostRule).
-->

---

<span class="kicker">Conclusion · 5 min</span>

# À vous

<p class="punch">« Une classe doit avoir… »</p>

<p class="punch" style="color:var(--muted)">Que des getters et des setters : de l'objet ?</p>

<!--
Faire compléter la phrase par plusieurs étudiants.
Puis revenir à la question du début.

Réponse attendue : non. C'est une structure de données. Un objet a un comportement et protège ses invariants
(Tell, don't ask). C'est ce qu'on appelle un modèle anémique quand tout le modèle est fait comme ça.
-->

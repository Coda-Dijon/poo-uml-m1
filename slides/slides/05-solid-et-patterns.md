---
layout: section
number: 5
part: SOLID et design patterns
---

# SOLID et design patterns

Évaluer un modèle, puis le faire évoluer sans tout casser.

---

<span class="kicker">Connexion · 10 min</span>

# L'Hyperloop temporel

> Bonus de ChronoTours : l'agence achète un **Hyperloop** à 50 chronitons fixes, mais qui ne va que vers les **années bissextiles**.

<div class="grid grid-cols-2 gap-8 mt-6">
<div class="box">

### Le coût

Une nouvelle sous-classe de `TimeMachine`. **0 classe modifiée.**

</div>
<div class="box box--accent">

### La destination

`checkRange(years)` ne reçoit que la **distance**, pas l'année d'arrivée. Il faut **modifier** `TimeMachine`.

</div>
</div>

<p class="lead mt-8">Un modèle n'est ouvert à l'extension que <mark>dans les directions qu'on a prévues</mark>.</p>

---

<span class="kicker">Concepts · Robert C. Martin</span>

# SOLID

| | Principe | En une phrase |
| --- | --- | --- |
| **S** | Single Responsibility | Une classe n'a qu'**une raison de changer** |
| **O** | Open / Closed | Ajouter un comportement sans **modifier** le code existant |
| **L** | Liskov Substitution | Une sous-classe peut **remplacer** sa mère sans surprise |
| **I** | Interface Segregation | Pas d'interface qui force à implémenter ce qu'on n'utilise pas |
| **D** | Dependency Inversion | Le métier dépend d'**abstractions**, pas de détails techniques |

<p class="mt-6">Ce ne sont pas des règles à cocher. Ce sont des <strong>questions</strong> à poser à un modèle.</p>

---

<span class="kicker">Concepts · SOLID se voit sur un diagramme</span>

# La signature visuelle des violations

| | Sur le diagramme, vous voyez… |
| --- | --- |
| **S** | Une classe au centre, reliée à tout, avec 15 méthodes de natures différentes (calcul, sauvegarde, notification) |
| **O** | Pas de hiérarchie là où il y a des « types », et un attribut `type : String` |
| **L** | Une sous-classe qui redéfinit une méthode… pour lever une exception |
| **I** | Une interface à 8 méthodes, des implémentations qui en laissent la moitié vides |
| **D** | Une flèche du **métier** vers une classe **technique** (base, API, SMS) |

<!--
C'est le lien avec la partie 6 : rétro-modéliser un code permet d'y repérer ces signatures
bien plus vite qu'en lisant 2 000 lignes.
-->

---

<span class="kicker">Concepts · Les patterns</span>

# Un pattern répond à une tension

<blockquote class="quote mt-2">
<p>« Chaque pattern décrit un problème qui se répète, puis le cœur de sa solution. »</p>
<p class="quote__by">Christopher Alexander, repris par le Gang of Four (1994)</p>
</blockquote>

<div class="grid grid-cols-3 gap-6 mt-8">
<div class="box">

### Strategy

**Tension :** une règle varie selon le cas, et on veut en ajouter.

</div>
<div class="box">

### Factory

**Tension :** la création d'un objet dépend d'une donnée (`"SHUTTLE"`), et elle est dupliquée.

</div>
<div class="box">

### Adapter

**Tension :** une API externe ne parle pas notre langage, et on ne veut pas qu'elle contamine le métier.

</div>
</div>

---

<span class="kicker">Concepts · Strategy</span>

# Une famille de règles interchangeables

<div class="grid grid-cols-2 gap-8">
<div>

```mermaid {scale: 0.8}
classDiagram
    class Ride {
        -PricingStrategy pricing
        +price() Credits
    }
    class PricingStrategy {
        <<interface>>
        +price(Route) Credits
    }
    Ride --> "1" PricingStrategy
    PricingStrategy <|.. PerLightYear
    PricingStrategy <|.. FlatRate
```

</div>
<div>

```java
public interface PricingStrategy {
    Credits price(Route route);
}

public record PerLightYear(Credits base, Credits perLy)
        implements PricingStrategy {
    public Credits price(Route route) {
        return base.plus(perLy.times(route.lightYears()));
    }
}
```

</div>
</div>

Vous l'avez déjà croisé : `CostRule` dans la Cabine-Portail, `Ticket.price()` dans CinéCoda. **OCP** en pratique.

---

<span class="kicker">Concepts · Factory</span>

# Un seul endroit pour créer

<div class="grid grid-cols-2 gap-8">
<div>

```java
// ChronoTours hexagonal
public enum TimeMachineType {
    CABIN(Cabin::new),
    DELOREAN(DeLorean::new),
    PORTAL(Portal::new);

    private final Supplier<TimeMachine> factory;

    public TimeMachine machine() {
        return factory.get();
    }
}
```

</div>
<div>

- La donnée externe (`"DELOREAN"` dans le JSON) est convertie **une seule fois** en objet.
- Le reste du code ne voit que `TimeMachine`.
- Ajouter une machine = **une ligne** dans l'énumération, plus la classe.

</div>
</div>

---

<span class="kicker">Concepts · Adapter</span>

# Traduire, à la frontière

<div class="grid grid-cols-2 gap-8">
<div>

```mermaid {scale: 0.8}
classDiagram
    class RideService
    class PaymentGateway {
        <<interface>>
        +charge(Passenger, Credits)
    }
    class GalacticBankAdapter
    class GalacticBankClient {
        +debitAccount(String, double, int)
    }
    RideService --> PaymentGateway
    PaymentGateway <|.. GalacticBankAdapter
    GalacticBankAdapter --> GalacticBankClient
```

</div>
<div>

- `PaymentGateway` est écrite **dans les mots du métier**.
- `GalacticBankAdapter` traduit vers l'API existante, avec ses `double` et ses codes devise.
- Le métier ne dépend plus de la banque : **DIP**. Et on peut la remplacer par un fake dans les tests.
- C'est exactement le rôle de `JpaTravellerRepository` dans ChronoTours.

</div>
</div>

---

<span class="kicker">Concepts · Le garde-fou</span>

# Un pattern sans tension, c'est de la sur-ingénierie

- Une **Strategy** pour une règle qui n'a jamais varié et ne variera pas : 3 fichiers pour un `return 30`.
- Une **Factory** qui ne crée qu'un seul type.
- Un **Adapter** autour de votre propre code.

<p class="lead mt-8">Commencez simple. Introduisez le pattern <mark>quand la tension apparaît</mark> : la deuxième variante, le deuxième fournisseur, le premier test impossible à écrire.</p>

<!--
Règle de trois, YAGNI. Les patterns ne sont pas un objectif, ce sont un vocabulaire partagé
pour nommer des solutions qu'on aurait peut-être trouvées seul.
-->

---
layout: statement
---

<span class="kicker">Pratique · 1h05 · en binôme</span>

# Space Taxi

La centrale de réservation de taxis spatiaux. Elle marche. Personne n'ose y toucher.

---

<span class="kicker">Pratique · Le code legacy</span>

# Un extrait de `RideService`

<div class="code-small">

```java
public Ride book(String passenger, String vehicleType, String from, String to, int seats) {
    Taxi taxi = switch (vehicleType) {
        case "SHUTTLE" -> new Shuttle();
        case "TELEPORTER" -> new Teleporter();
        case "HYPERWAGON" -> new HyperWagon();
        case "CARGO" -> new CargoShip();
        default -> throw new IllegalArgumentException("Type inconnu : " + vehicleType);
    };
    if (!(taxi instanceof CargoShip)) {
        taxi.addPassengers(seats);
    }
    double price = switch (vehicleType) {
        case "SHUTTLE" -> 12 + 3 * StarMap.lightYears(from, to);
        case "TELEPORTER" -> 80;
        case "CARGO" -> 200;
        default -> 25 + 1.5 * StarMap.lightYears(from, to);
    };
    new GalacticBankClient().debitAccount(passenger, price, 42);
    Ride ride = new Ride(nextId++, passenger, taxi, from, to, price);
    ride.status = "WAITING";
    rides.add(ride);
    new HoloNotifier().send(passenger, "Course " + ride.id + " confirmée : " /* ... */);
    return ride;
}
```

</div>

<div class="source">Code complet et test d'approbation : poo-uml-m1 · exercices/05-space-taxi</div>

---

<span class="kicker">Pratique · La mission</span>

# Évaluer, puis faire évoluer

<span class="timer">1h05 · binôme</span>

| Étape | Durée | Livrable |
| --- | --- | --- |
| 1. Rétro-modéliser le code en diagramme de classes | 15 min | `AVANT.md` en Mermaid |
| 2. Audit SOLID : pour chaque principe, une violation et sa preuve | 15 min | La grille d'audit |
| 3. Diagramme cible avec **au plus 2 patterns**, justifiés | 15 min | `APRES.md` en Mermaid |
| 4. Refactorer **un seul axe**, sous le test d'approbation | 20 min | Test toujours vert |

<p class="mt-4">Le test d'approbation est votre <strong>filet de sécurité</strong> : lancez-le après chaque petit pas.</p>

---

<span class="kicker">Pratique · Étape 2</span>

# La grille d'audit

| | Où dans le code ? | Ce que ça empêche | Coût si on ne fait rien |
| --- | --- | --- | --- |
| **S** | | | |
| **O** | | | |
| **L** | | | |
| **I** | | | |
| **D** | | | |

<p class="mt-6">Ne corrigez rien à cette étape. Une violation qu'on ne paie jamais n'est <strong>pas</strong> une priorité.</p>

<!--
Les 5 défauts volontaires du legacy :
S : RideService calcule, débite, sauvegarde, notifie
O : switch sur vehicleType pour la création et pour le prix
L : CargoShip extends Taxi, addPassengers() lève UnsupportedOperationException
I : interface Vehicle avec fly(), teleport(), dock(), refuelPlasma() : le Teleporter ne vole pas
D : new GalacticBankClient() et new HoloNotifier() en dur
Bonus : status en String modifié de l'extérieur (encapsulation).
-->

---

<span class="kicker">Conclusion · 10 min</span>

# Ce que vous n'avez pas fait

<div class="grid grid-cols-2 gap-8 mt-4">
<div class="box">

### Quel pattern n'avez-vous **pas** utilisé ?

Pourquoi ? Quelle tension manquait ?

</div>
<div class="box">

### Quel axe avez-vous refactoré ?

Combien de fois avez-vous lancé le test ? Est-il resté vert ?

</div>
</div>

<p class="lead mt-8">SOLID sert à <mark>évaluer</mark> un modèle. Les patterns servent à le <mark>faire évoluer</mark>. Les tests servent à <mark>oser</mark>.</p>

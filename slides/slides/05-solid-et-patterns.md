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

<div class="versus">
<div class="icon-card is-key"><ph-plus-circle-duotone /><span class="t">Le coût</span><span class="d">une sous-classe, 0 modification</span></div>
<span class="vs">≠</span>
<div class="icon-card is-dashed"><ph-calendar-x-duotone /><span class="t">La destination</span><span class="d">il faut modifier <code>TimeMachine</code></span></div>
</div>

<p class="punch">Ouvert à l'extension… <mark>dans les directions prévues</mark>.</p>

<!--
Bonus de ChronoTours : l'agence achète un Hyperloop à 50 chronitons fixes, mais qui ne va que vers les années bissextiles.

- Le coût : une nouvelle sous-classe de TimeMachine. 0 classe modifiée.
- La destination : checkRange(years) ne reçoit que la distance, pas l'année d'arrivée. Il faut modifier TimeMachine.

Un modèle n'est ouvert à l'extension que dans les directions qu'on a prévues.
-->

---

<span class="kicker">Concepts · Robert C. Martin</span>

# SOLID

<div class="icon-cards c5">
<div class="icon-card"><span class="big-word" style="font-size:72px">S</span><span class="d">une raison de changer</span></div>
<div class="icon-card"><span class="big-word" style="font-size:72px">O</span><span class="d">étendre sans modifier</span></div>
<div class="icon-card"><span class="big-word" style="font-size:72px">L</span><span class="d">remplacer sans surprise</span></div>
<div class="icon-card"><span class="big-word" style="font-size:72px">I</span><span class="d">pas de méthode imposée inutile</span></div>
<div class="icon-card is-key"><span class="big-word" style="font-size:72px">D</span><span class="d">dépendre d'abstractions</span></div>
</div>

<p class="punch">Des questions, pas des cases à cocher.</p>

<!--
- S, Single Responsibility : une classe n'a qu'une raison de changer.
- O, Open / Closed : ajouter un comportement sans modifier le code existant.
- L, Liskov Substitution : une sous-classe peut remplacer sa mère sans surprise.
- I, Interface Segregation : pas d'interface qui force à implémenter ce qu'on n'utilise pas.
- D, Dependency Inversion : le métier dépend d'abstractions, pas de détails techniques.

Ce ne sont pas des règles à cocher. Ce sont des questions à poser à un modèle.
-->

---

<span class="kicker">Concepts · SOLID se voit sur un diagramme</span>

# La signature visuelle des violations

| | Sur le diagramme |
| --- | --- |
| **S** | une classe au centre, reliée à tout |
| **O** | un attribut `type : String` |
| **L** | une redéfinition qui lève une exception |
| **I** | une interface à 8 méthodes, à moitié vides |
| **D** | une flèche du **métier** vers la **technique** |

<!--
- S : une classe au centre, reliée à tout, avec 15 méthodes de natures différentes (calcul, sauvegarde, notification).
- O : pas de hiérarchie là où il y a des « types », et un attribut type : String.
- L : une sous-classe qui redéfinit une méthode… pour lever une exception.
- I : une interface à 8 méthodes, des implémentations qui en laissent la moitié vides.
- D : une flèche du métier vers une classe technique (base, API, SMS).

C'est le lien avec la partie 6 : rétro-modéliser un code permet d'y repérer ces signatures
bien plus vite qu'en lisant 2 000 lignes.
-->

---

<span class="kicker">Concepts · Les patterns</span>

# Un pattern répond à une tension

<div class="icon-cards c3">
<div class="icon-card"><ph-strategy-duotone /><span class="t">Strategy</span><span class="d">une règle qui varie</span></div>
<div class="icon-card"><ph-factory-duotone /><span class="t">Factory</span><span class="d">une création dupliquée</span></div>
<div class="icon-card"><ph-plugs-connected-duotone /><span class="t">Adapter</span><span class="d">une API qui ne parle pas métier</span></div>
</div>

<blockquote class="quote mt-10">
<p>« Chaque pattern décrit un problème qui se répète, puis le cœur de sa solution. »</p>
<p class="quote__by">Christopher Alexander, repris par le Gang of Four (1994)</p>
</blockquote>

<!--
- Strategy. Tension : une règle varie selon le cas, et on veut en ajouter.
- Factory. Tension : la création d'un objet dépend d'une donnée ("SHUTTLE"), et elle est dupliquée.
- Adapter. Tension : une API externe ne parle pas notre langage, et on ne veut pas qu'elle contamine le métier.
-->

---

<span class="kicker">Concepts · Strategy</span>

# Une famille de règles interchangeables

<div class="grid grid-cols-2 gap-8">
<div>

```mermaid {scale: 1.05}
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

public record PerLightYear(
        Credits base, Credits perLy)
        implements PricingStrategy {
    public Credits price(Route route) {
        return base.plus(
            perLy.times(route.lightYears()));
    }
}
```

</div>
</div>

<!--
Vous l'avez déjà croisé : CostRule dans la Cabine-Portail (partie 2), Ticket.price() dans CinéCoda.
C'est OCP en pratique : une nouvelle tarification = une nouvelle classe, rien à modifier.
-->

---

<span class="kicker">Concepts · Factory</span>

# Un seul endroit pour créer

<div class="grid grid-cols-[3fr_2fr] gap-8">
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

<p class="punch" style="margin-top:0"><code>"DELOREAN"</code></p>
<p class="punch">↓ une seule fois</p>
<p class="punch"><code>TimeMachine</code></p>

</div>
</div>

<!--
- La donnée externe ("DELOREAN" dans le JSON) est convertie une seule fois en objet.
- Le reste du code ne voit que TimeMachine.
- Ajouter une machine = une ligne dans l'énumération, plus la classe.
-->

---

<span class="kicker">Concepts · Adapter</span>

# Traduire, à la frontière

```mermaid {scale: 1.25}
classDiagram
    direction LR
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

<p class="punch">Le métier ne dépend plus de la banque : <mark>DIP</mark>.</p>

<!--
- PaymentGateway est écrite dans les mots du métier.
- GalacticBankAdapter traduit vers l'API existante, avec ses double et ses codes devise.
- Le métier ne dépend plus de la banque : DIP. Et on peut la remplacer par un fake dans les tests.
- C'est exactement le rôle de JpaTravellerRepository dans ChronoTours.
-->

---

<span class="kicker">Concepts · Le garde-fou</span>

# Un pattern sans tension, c'est de la sur-ingénierie

<div class="icon-cards c3">
<div class="icon-card is-dashed"><ph-strategy-duotone /><span class="t">3 fichiers</span><span class="d">pour un <code>return 30</code></span></div>
<div class="icon-card is-dashed"><ph-factory-duotone /><span class="t">1 seul type</span><span class="d">créé par la Factory</span></div>
<div class="icon-card is-dashed"><ph-plugs-connected-duotone /><span class="t">Un Adapter</span><span class="d">autour de votre code</span></div>
</div>

<p class="punch">Attendez <mark>la deuxième variante</mark>.</p>

<!--
- Une Strategy pour une règle qui n'a jamais varié et ne variera pas : 3 fichiers pour un return 30.
- Une Factory qui ne crée qu'un seul type.
- Un Adapter autour de votre propre code.

Commencez simple. Introduisez le pattern quand la tension apparaît : la deuxième variante,
le deuxième fournisseur, le premier test impossible à écrire.

Règle de trois, YAGNI. Les patterns ne sont pas un objectif, ce sont un vocabulaire partagé
pour nommer des solutions qu'on aurait peut-être trouvées seul.
-->

---
layout: statement
---

<span class="kicker">Pratique · 1h05 · en binôme</span>

# Space Taxi

<div class="hero-icon">
<ph-rocket-launch-duotone />
<p>Elle marche. <mark>Personne n'ose y toucher.</mark></p>
</div>

<!--
La centrale de réservation de taxis spatiaux. Du code legacy, avec un test d'approbation vert
qui sert de filet de sécurité.
-->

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

<!--
Laisser 1 minute de lecture silencieuse. Demander : combien de raisons de changer voyez-vous dans cette méthode ?
(création, tarification, paiement, statut, stockage, notification)
-->

---

<span class="kicker">Pratique · La mission · 1h05 · binôme</span>

# Évaluer, puis faire évoluer

<div class="steps">
<div v-click><span class="n">15 min</span><ph-magnifying-glass-duotone /><span class="t">Rétro-modéliser</span><span class="d"><code>AVANT.md</code></span></div>
<div v-click><span class="n">15 min</span><ph-clipboard-text-duotone /><span class="t">Auditer</span><span class="d">une violation par lettre</span></div>
<div v-click><span class="n">15 min</span><ph-compass-tool-duotone /><span class="t">Cibler</span><span class="d"><code>APRES.md</code>, 2 patterns max</span></div>
<div v-click class="is-key"><span class="n">20 min</span><ph-wrench-duotone /><span class="t">Refactorer</span><span class="d">un axe, test vert</span></div>
</div>

<!--
1. Rétro-modéliser le code en diagramme de classes. Livrable AVANT.md en Mermaid. 15 min
2. Audit SOLID : pour chaque principe, une violation et sa preuve. La grille d'audit. 15 min
3. Diagramme cible avec au plus 2 patterns, justifiés. APRES.md en Mermaid. 15 min
4. Refactorer un seul axe, sous le test d'approbation. Test toujours vert. 20 min

Le test d'approbation est leur filet de sécurité : le lancer après chaque petit pas.
-->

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

<!--
Ne corrigez rien à cette étape. Une violation qu'on ne paie jamais n'est pas une priorité.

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

<div class="versus">
<div class="icon-card"><ph-prohibit-duotone /><span class="t">Le pattern écarté</span><span class="d">quelle tension manquait ?</span></div>
<span class="vs">+</span>
<div class="icon-card"><ph-check-circle-duotone /><span class="t">L'axe refactoré</span><span class="d">le test est-il resté vert ?</span></div>
</div>

<div class="steps" style="margin-top:28px">
<div><ph-scales-duotone /><span class="t">SOLID évalue</span></div>
<div><ph-puzzle-piece-duotone /><span class="t">Les patterns font évoluer</span></div>
<div class="is-key"><ph-shield-check-duotone /><span class="t">Les tests font oser</span></div>
</div>

<!--
- Quel pattern n'avez-vous pas utilisé ? Pourquoi ? Quelle tension manquait ?
- Quel axe avez-vous refactoré ? Combien de fois avez-vous lancé le test ? Est-il resté vert ?

SOLID sert à évaluer un modèle. Les patterns servent à le faire évoluer. Les tests servent à oser.
-->

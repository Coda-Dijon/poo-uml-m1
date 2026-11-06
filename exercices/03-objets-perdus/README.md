# Le Bureau des Objets Perdus du Multivers

> **Langage :** Java (sans framework)
>
> **Durée :** 1h10, en binôme
>
> **Objectif :** passer d'un besoin métier à un diagramme de classes avec ses multiplicités, le faire relire, puis le coder.

## 1. Le contexte

Tout ce qui se perd dans une dimension finit quelque part. Ici.

Le **Bureau des Objets Perdus du Multivers** reçoit chaque jour des objets égarés venus de toutes les dimensions. Jusqu'à présent, tout était noté dans un grand registre papier. Résultat :

- un grimoire hurlant rangé dans un casier ordinaire a réveillé tout le quartier ;
- un client est reparti avec une montre qui s'était évaporée depuis 2 jours (il avait un reçu, pas de montre) ;
- un parapluie a été rendu deux fois, à deux personnes différentes.

Le bureau veut un **noyau logiciel** qui refuse ces situations au lieu de les laisser arriver.

## 2. Le métier, expliqué par le chef de guichet

### 2.1 Les dimensions

> « Chaque dimension a un nom. Certaines sont **stables**, comme Terre-616 : leurs objets se conservent ici indéfiniment. D'autres sont **instables** : leurs objets **s'évaporent** au bout d'un certain nombre de jours passés hors de chez eux. 7 jours pour la Dimension Miroir, 2 jours pour la Zone Fantôme. »

Un objet déposé le 1ᵉʳ novembre et venant de la Zone Fantôme s'évapore le 3 novembre : à partir de cette date, il n'est plus là.

### 2.2 Les objets et les casiers

> « Un objet trouvé a une description, une dimension d'origine et une date de dépôt. Certains objets sont **dangereux**. »

Le bureau possède ses **casiers**. Ils n'existent pas en dehors du bureau, et leur nombre est fixé à l'ouverture.

- Il existe des **casiers standard** (numérotés S1, S2…) et des **casiers de confinement** (C1, C2…).
- Un objet dangereux va **obligatoirement** dans un casier de confinement. Un objet qui ne l'est pas va dans un casier standard.
- Un casier contient **au plus un** objet.
- Un objet évaporé ne prend plus de place : son casier redevient libre.
- S'il n'y a plus de casier libre du bon type, le dépôt est **refusé**.

> « Et on parle d'acheter des casiers réfrigérés pour les objets de la Dimension Glaciaire. Je ne veux pas que ça casse tout. »

### 2.3 Les déclarants et les réclamations

> « Quelqu'un qui a perdu un objet commence par faire une **déclaration de perte** : son nom, sa dimension et la description de l'objet. Ensuite, il peut venir le **réclamer**. »

Une réclamation est **refusée**, avec son motif, si :

1. le déclarant n'a pas déclaré la perte de cet objet ;
2. l'objet a déjà été restitué ;
3. le déclarant ne vient pas de la même dimension que l'objet ;
4. l'objet s'est évaporé.

Une réclamation acceptée **restitue** l'objet et **libère** son casier. Un refus ne change rien.

### 2.4 Ce que le chef de guichet veut savoir

| # | Question | Exemple |
| --- | --- | --- |
| Q1 | Combien de casiers sont libres à telle date ? | 4 |
| Q2 | Qu'y a-t-il dans les casiers occupés à telle date ? | Casier C1 : Sabre laser instable (Zone Fantôme) |

## 3. Ce qui vous est demandé

| Étape | Durée | Livrable |
| --- | --- | --- |
| 1. Le vocabulaire : noms, verbes, règles, et l'objet qui garde chaque règle | 10 min | `GLOSSAIRE.md` |
| 2. Le diagramme de classes, avec les **multiplicités** | 25 min | `MODELE.md` en Mermaid |
| 3. La revue croisée avec un autre binôme (grille ci-dessous) | 10 min | 2 remarques reçues, 2 données |
| 4. Le code du modèle et le `Main` du scénario | 25 min | `mvn test` au vert |

### 3.1 Grille de revue croisée

| # | Question |
| --- | --- |
| 1 | Chaque classe a-t-elle au moins un **comportement** ? |
| 2 | Chaque relation a-t-elle ses **multiplicités** ? Se lisent-elles dans les deux sens ? |
| 3 | Chaque **règle** de la section 2 a-t-elle un objet **gardien** identifiable ? |
| 4 | Les **compositions** sont-elles justifiées (« n'existe pas sans ») ? |
| 5 | Ajouter des casiers réfrigérés demande-t-il de modifier des classes existantes ? |
| 6 | Y a-t-il une donnée **redondante** (stockée alors qu'elle se calcule) ? |

### 3.2 Scénario (à rejouer dans `Main`)

Le jour J est le **01/11/2026**.

1. Ouvrir le **Bureau central** avec 3 casiers standard et 1 casier de confinement. Les dimensions : Terre-616 (stable), Dimension Miroir (7 jours), Zone Fantôme (2 jours).
   Afficher les casiers libres le 01/11 → **4**.
2. Le 01/11, déposer :
   - « Parapluie inversé », de la Dimension Miroir → casier **S1** ;
   - « Montre à remonter le temps », de la Zone Fantôme → casier **S2** ;
   - « Grimoire hurlant », de Terre-616, **dangereux** → casier **C1** ;
   - « Sabre laser instable », de la Zone Fantôme, **dangereux** → **refus** (aucun casier de confinement libre).

   Afficher les casiers libres le 01/11 → **1**.
3. Déclarations de perte :
   - Alice (Dimension Miroir) : « Parapluie inversé » ;
   - Zoé (Terre-616) : « Montre à remonter le temps » ;
   - Bob-Prime (Zone Fantôme) : « Montre à remonter le temps » ;
   - Morgane (Terre-616) : « Grimoire hurlant ».
4. Réclamations :
   - le 02/11, Bob-Prime réclame le parapluie → **refus** (pas de déclaration) ;
   - le 02/11, Zoé réclame la montre → **refus** (mauvaise dimension) ;
   - le 04/11, Bob-Prime réclame la montre → **refus** (évaporée le 03/11) ;
   - le 05/11, Alice réclame le parapluie → **restitué** ;
   - le 06/11, Alice réclame à nouveau le parapluie → **refus** (déjà restitué) ;
   - le 10/11, Morgane réclame le grimoire → **restitué**.
5. Le 10/11 : afficher les casiers libres → **4** (la montre s'est évaporée), puis déposer à nouveau le sabre laser, dangereux → casier **C1**.
6. Bilan du 10/11 : le contenu des casiers occupés (**Q2**), puis les casiers libres → **3**.

### 3.3 Le test d'acceptance

`java/src/test/java/perdus/AcceptanceTest.java` exécute votre `Main` et compare tout ce qu'il affiche au fichier `AcceptanceTest.scenario_de_demonstration.approved.txt`. Ce fichier est la **sortie attendue**, au caractère près : lisez-le avant de commencer et ne le modifiez pas.

```bash
cd java
mvn test
```

### 3.4 Contraintes techniques

- Java 25 ou plus, sans framework, tout en mémoire.
- Une règle violée lève une **exception** avec son motif. Le modèle n'affiche rien : c'est `Main` qui affiche.
- Pas de `LocalDate.now()` dans le modèle : la date est toujours passée en paramètre.
- Les dates s'affichent au format `dd/MM/yyyy`.

## 4. Pour ceux qui finissent en avance

1. Ajoutez les **casiers réfrigérés** : ils n'acceptent que les objets de la Dimension Glaciaire. Combien de classes existantes avez-vous modifiées ?
2. Le bureau veut savoir **quel jour** chaque objet encore présent va s'évaporer. Qui doit répondre ?

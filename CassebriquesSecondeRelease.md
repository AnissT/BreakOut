# Structuration du projet pour la version 9

## Organisation des classes

### Modifications des classes existantes

1. **Classe `Brick`** :
   - Ajouter un champ de type `Sprite` pour chaque brique, représentant un bonus ou un malus. Ce champ permettra de gérer l'effet spécial d'une brique (par exemple, augmenter la taille du paddle, ralentir la balle, etc.).

2. **Classe `Paddle`** :
   - Implémenter une méthode qui gère le déplacement du paddle en fonction de la position de la souris.
   - Modifier les variables statiques de la classe pour que la vitesse initiale du paddle soit définie par une valeur statique, lue depuis la classe `Parametre`. Cette modification permettra de personnaliser la vitesse du paddle en fonction des préférences de l'utilisateur.

3. **Classe `Ball`** :
   - Modifier la classe afin que la vitesse de départ de la balle soit définie par l'utilisateur via les paramètres de la classe `Parametre`. Cela permettra à l'utilisateur de configurer la vitesse de la balle selon ses préférences.

4. **Classe `WelcomePanel`** :
   - Ajouter des effets visuels et sonores (animations, transitions, etc.) pour améliorer l'expérience utilisateur.
   - Afficher les différents niveaux disponibles dans le jeu et permettre à l'utilisateur de débloquer et d'accéder à ces niveaux une fois qu'ils sont déverrouillés.

5. **Classe `GamePanel`** :
   - Ajouter des instructions dans la méthode `extract()` pour gérer l'application des malus et des bonus associés aux briques. Cette modification permettra de prendre en compte les effets spéciaux des briques (par exemple, augmenter la taille du paddle ou modifier la vitesse de la balle).

### Nouvelles classes à ajouter

1. **Classe `Parametre`** :
   - Cette classe permettra à l'utilisateur de modifier la vitesse du paddle et de la balle, tout en définissant une vitesse minimale pour chaque niveau du jeu.
   - L'utilisateur pourra également choisir s'il veut jouer avec la souris ou avec le clavier.
   - Les préférences de l'utilisateur seront stockées dans des champs accessibles par les autres classes pour configurer le jeu en conséquence.

2. **Classe `Sound`** :
   - Cette classe sera responsable de la gestion des effets sonores dans le jeu. Elle contiendra une méthode `launch()` permettant de lancer un fichier sonore spécifique (par exemple, lors de la collision avec une brique, un malus ou un bonus).

---

## Objectifs pour la version 9

1. **Délai :** Le jeu interactif doit être fonctionnel avec toutes les fonctionnalités mentionnées dans un délai de 15 jours.
   
2. **Répartition des tâches :** Chaque membre du groupe sera responsable de l'implémentation de la fonctionnalité liée à la classe qu'il doit développer ou modifier.

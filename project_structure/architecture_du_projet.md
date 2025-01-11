![Class_Design_Diagram](D:\upcite\pre-pro\casse-briques\Class_Design_Diagram.png)

### Résumé

- **CollisionHandler** : Gère la physique et les sons liés aux interactions des objets.
- **Level** : Gère la configuration, les données et les outils de création des niveaux.
- **Main** : Contient la logique principale du jeu et la gestion des scènes.
- **Panels** : Gère les éléments de l'interface utilisateur comme les menus, les barres d'outils et les écrans de fin de jeu.
- **Sprite** : Définit les objets du jeu et leurs comportements, constituant les éléments essentiels du gameplay.

------

### **CollisionHandler**

1. `CollisionHandler.java`:
   - Gère la détection des collisions entre les objets du jeu (par exemple, balle et raquette, balle et briques).
2. `SoundLauncher.java`:
   - Gère les effets sonores déclenchés par les collisions (par exemple, destruction de briques, rebond sur la raquette).
   - Prend en charge la lecture, l'arrêt et la gestion des ressources audio.

------

### **Level**

1. `BrickInfo.java`:

   - Stocke les métadonnées des briques, telles que la position, le type ou l'état (par exemple, normal, renforcé, bonus).
   - Inclut également des méthodes pour gérer les propriétés spécifiques des briques.

2. `LevelData.java`

    :

   - Représente la structure des données pour la configuration des niveaux.
   - Comprend des méthodes pour charger, sauvegarder et analyser les données de niveaux depuis des fichiers.

3. `LevelEditor.java`

    :

   - Fournit des fonctionnalités pour créer ou modifier des niveaux de jeu.
   - Inclut une interface graphique pour concevoir et modifier les niveaux.

------

### **Main**

1. `GameScene.java` :
   - Sert de point d'entrée principal pour la scène du jeu.
   - Gère les éléments graphiques du jeu et intègre la logique du gameplay, le rendu et les entrées utilisateur.

------

### **Panels**

1. `GameOver.java` :
   - Représente le panneau ou l'écran affiché lorsque le jeu est terminé.
   - Inclut des options pour recommencer, consulter les scores ou revenir au menu principal.
2. `GamePanel.java` :
   - Représente l'interface principale de jeu, contenant le terrain de jeu et les contrôles associés.
   - Gère les interactions entre les éléments du jeu pendant la partie active.
3. `GamePanelToolBar.java` :
   - Fournit des outils ou contrôles supplémentaires liés au panneau de jeu (par exemple, paramètres).
4. `Icones.java` :
   - Gère les icônes graphiques utilisées dans les panneaux.
   - Inclut des méthodes pour le rendu et la gestion des ressources d'icônes.
5. `LevelIcons.java` :
   - Probablement une extension de `Icones` pour gérer les icônes ou ressources spécifiques aux niveaux.
6. `StackPanel.java` :
   - Gère les panneaux empilés dans l'interface utilisateur.
7. `SuperClassPanel.java` :
   - Sert de classe de base pour les autres panneaux, fournissant des fonctionnalités communes.
   - Héritée par des panneaux comme `GameOver`, `GamePanel` et `WelcomePanel`.
8. `WelcomePanel.java` :
   - Représente l'écran d'accueil ou le menu principal.
   - Inclut des options pour démarrer le jeu ou charger des niveaux.
9. `WinnerPanel.java` :
   - Représente le panneau ou l'écran affiché lorsque le joueur gagne un niveau ou le jeu.
   - Inclut des options pour passer au niveau suivant ou consulter les scores.

------

### **Sprite**

1. `Sprite.java` :
   - Sert de classe de base pour tous les objets du jeu pouvant apparaître et se déplacer (par exemple, raquette, balle, briques).
   - Inclut des propriétés comme la position, la vitesse et la logique de rendu.
2. `Ball.java` :
   - Représente la balle dans le jeu, héritant la logique de mouvement et de collision de `Sprite`.
3. `Bonus.java` :
   - Représente les objets bonus ou les power-ups qui apparaissent pendant le jeu.
   - Inclut la logique pour déclencher des effets lorsqu'ils sont collectés par le joueur.
4. `Brick.java` :
   - Représente la classe de base pour tous les types de briques.
   - Inclut des propriétés comme la position et le comportement lors des collisions.
5. `NormalBrick.java` :
   - Représente une brique standard sans propriétés ou effets spéciaux.
6. `StrongBrick.java` :
   - Représente une brique nécessitant plusieurs coups pour être détruite.
   - Inclut une logique pour donner un retour visuel lorsqu'elle est partiellement endommagée.
7. `PowerUpBrick.java` :
   - Représente une brique qui libère un power-up lorsqu'elle est détruite.
8. `Paddle.java` :
   - Représente la raquette du joueur, contrôlée via les entrées utilisateur.
   - Inclut la logique pour le mouvement et les interactions avec la balle.
9. `Laser.java` :
   - Représente un laser ou projectile tiré par la raquette ou une autre entité.
10. `Tir.java` :
    - Représente un type spécifique de projectile ou de bonus.
![Class_Design_Diagram](D:\upcite\pre-pro\casse-briques\Class_Design_Diagram.png)



### Summary

- **CollisionHandler**: Focuses on physics and audio related to object interactions.
- **Level**: Manages level configuration, data, and creation tools.
- **Main**: Contains core game logic and scene management.
- **Panels**: Handles user interface components like menus, toolbars, and game over screens.
- **Sprite**: Defines game objects and their behaviors, serving as the core gameplay elements.

---

### **CollisionHandler**

1. **`CollisionHandler.java`**:
   - handles collision detection between objects in the game (e.g., ball and paddle, ball and bricks).
2. **`SoundLauncher.java`**:
   - manages sound effects triggered by collisions (e.g., brick breaking, paddle bouncing).
   - handles playing, stopping, and managing audio resources.

------

### **Level**

1. **`BrickInfo.java`**:
   - stores metadata about bricks, such as position, type, or state (e.g., normal, strong, power-up).
   - also includes methods for managing brick-specific properties.
2. **`LevelData.java`**:
   - represents the data structure for level configurations.
   - includes methods for loading, saving, and parsing level data from files.
3. **`LevelEditor.java`**:
   - provides functionality to create or edit game levels.
   - includes a graphical user interface for designing and modifying levels.

------

### **Main**

1. `GameScene.java`:
   - serves as the main entry point for the game scene.
   - Manages the game's graphical elements and integrates gameplay logic, rendering, and user input.

------

### **Panels**

1. **`GameOver.java`**:
   - represents the panel or screen shown when the game is over.
   - includes options to restart, view scores, or return to the main menu.
2. **`GamePanel.java`**:
   - represents the primary gameplay interface, containing the game field and related controls.
   - manages the interaction between game elements during active play.
3. **`GamePanelToolBar.java`**:
   - provides additional tools or controls related to the game panel (e.g., settings).
4. **`Icones.java`**:
   - handles graphical icons used across panels.
   - includes methods for rendering and managing icon assets.
5. **`LevelIcons.java`**:
   - Likely extends `Icones` to manage level-specific icons or assets.
6. **`StackPanel.java`**:
   - manages stacked panels in the user interface.
7. **`SuperClassPanel.java`**:
   - serves as a base class for other panels, providing shared functionality.
   - Inherited by panels like `GameOver`, `GamePanel`, and `WelcomePanel`.
8. **`WelcomePanel.java`**:
   - represents the welcome or main menu screen.
   - includes options to start the game, load levels.
9. **`WinnerPanel.java`**:
   - represents the panel or screen shown when the player wins a level or game.
   - includes options to proceed to the next level or view scores.

------

### **Sprite**

1. **`Sprite.java`**:
   - serves as a base class for all game objects that can appear and move in the game (e.g., paddle, ball, bricks).
   - includes properties like position, velocity, and rendering logic.
2. **`Ball.java`**:
   - Represents the ball in the game, inheriting movement and collision logic from `Sprite`.
3. **`Bonus.java`**:
   - Represents bonus items or power-ups that appear during gameplay.
   - includes logic for triggering effects when collected by the player.
4. **`Brick.java`**:
   - Represents the base class for all brick types.
   - Includes properties like position and behavior on collision.
5. **`NormalBrick.java`**:
   - Represents a standard brick with no special properties or effects.
6. **`StrongBrick.java`**:
   - Represents a brick that requires multiple hits to break.
   - includes logic for visual feedback when partially damaged.
7. **`PowerUpBrick.java`**:
   - Represents a brick that releases a power-up when broken.
8. **`Paddle.java`**:
   - Represents the player's paddle, controlled via user input.
   - Includes logic for movement and interactions with the ball.
9. **`Laser.java`**:
   - represents a laser or projectile fired by the paddle or another entity.
10. **`Tir.java`**:

- a specific type of projectile type of bonus

------


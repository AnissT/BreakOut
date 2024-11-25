# Casse-Brique Game Structure

## 1. Class: `GameFrame`

### Description:
This class represents the main window of the game.

### Variables:

- `JFrame frame`: The main game window.
- `GamePanel panel`: The panel where the game logic and rendering will happen.

### Methods:
- `void initializeFrame()`: Initializes the JFrame, sets size, and adds the game panel.


---

## 2. Class: `GamePanel`
### Description:
The game panel where all the game elements are drawn and updated.

### Variables:
- `Ball ball`: Represents the ball in the game.
- `Paddle paddle`: Represents the player's paddle.
- `Brick[] bricks`: Array of bricks to be broken.
- `Timer timer`: Used to control the game update frequency.
- `boolean running`: Indicates whether the game is running or paused.

### Methods:
- `GamePanel()`: Constructor that initializes game elements and sets up key listeners.
- `void paintComponent(Graphics g)`: Renders the game objects.
- `void update()`: Updates the position of the ball, checks collisions, and updates the game state.
- `void checkCollisions()`: Detects collisions between the ball and bricks, paddle, or window boundaries.
- `void resetGame()`: Resets the game state when the player wins or loses.

---

## 3. Class: `Ball`
### Description:
Represents the ball that bounces around and breaks the bricks.

### Variables:
- `int x, y`: Position of the ball.
- `int diameter`: Size of the ball.
- `float xVelocity, yVelocity`: Speed and direction of the ball.
- `Color color`: Color of the ball.

### Methods:
- `Ball(int startX, int startY)`: Constructor to initialize position and velocity.
- `void move()`: Updates the ball's position based on velocity.
- `void draw(Graphics g)`: Draws the ball on the screen.
- `Rectangle getBounds()`: Returns the bounds of the ball for collision detection.

---

## 4. Class: `Paddle`
### Description:
Represents the paddle controlled by the player.

### Variables:
- `int x, y`: Position of the paddle.
- `int width, height`: Dimensions of the paddle.
- `float xVelocity`: Horizontal speed of the paddle.
- `Color color`: Color of the paddle.

### Methods:
- `Paddle(int startX, int startY)`: Constructor to initialize the paddle position.
- `void move()`: Updates the paddle position based on user input.
- `void draw(Graphics g)`: Draws the paddle on the screen.
- `Rectangle getBounds()`: Returns the bounds of the paddle for collision detection.
- `void keyPressed(KeyEvent e)`: Handles left and right arrow key presses.
- `void keyReleased(KeyEvent e)`: Handles key release to stop the paddle's movement.

---

## 5. Class: `Brick`
### Description:
Represents a single brick in the game that the ball can break.

### Variables:
- `int x, y`: Position of the brick.
- `int width, height`: Dimensions of the brick.
- `boolean isBroken`: Indicates whether the brick has been broken.
- `Color color`: Color of the brick.

### Methods:
- `Brick(int startX, int startY)`: Constructor to initialize the brick position and size.
- `void draw(Graphics g)`: Draws the brick on the screen if not broken.
- `Rectangle getBounds()`: Returns the bounds of the brick for collision detection.

---

## 6. Class: `CollisionHandler`
### Description:
Utility class that checks for and handles collisions between different game objects.

### Methods:
- `boolean checkCollision(Rectangle obj1, Rectangle obj2)`: Checks if two objects have collided.
- `void handleBallBrickCollision(Ball ball, Brick brick)`: Handles the logic when a ball hits a brick.
- `void handleBallPaddleCollision(Ball ball, Paddle paddle)`: Handles the logic when the ball hits the paddle.

---

## 7. Class: `RunGame`
### Description:
Utility class that that'll run the game.

### Methods:
- `public static void main(String[] args)`: Starts the game by creating an instance of `GameFrame`.

---
## 8. Class: `Sprite`  
### Description:  
Abstract class representing a game object (sprite) that has an image and can interact with the game panel, including movement, collision detection, and destruction.

### Methods:
- `void draw(GraphicsContext gc)`: Draws the sprite onto the canvas using the given `GraphicsContext`.
- `void destroy()`: Handles the logic for destroying the sprite, typically removing it from the game.
- `boolean collidesWith(Sprite other)`: Checks if this sprite collides with another sprite by comparing their boundaries.
- `Rectangle2D getBoundary()`: Returns the boundary of the sprite as a `Rectangle2D`, used for collision detection.
- `void move(double dx, double dy)`: Moves the sprite by the specified amounts in the x and y directions and checks if it goes out of bounds.
- `void checkBounds()`: Checks if the sprite is out of the bounds of the game panel and performs the appropriate action (e.g., destroying the sprite).

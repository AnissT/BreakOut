#Code to generate a class design diagram for the project casse-briques

from graphviz import Digraph

# Create a directed graph
dot = Digraph()

# Applications
dot.node("Application", shape="rectangle")
dot.node("LevelEditor", shape="rectangle")
dot.node("GameScene", shape="rectangle")
dot.edge("Application", "LevelEditor")
dot.edge("Application", "GameScene")

# Panels
dot.node("SuperClassPanel", shape="rectangle")
dot.node("GameOver", shape="rectangle")
dot.node("GamePanel", shape="rectangle")
dot.node("GamePanelToolBar", shape="rectangle")
dot.node("Icones", shape="rectangle")
dot.node("LevelIcons", shape="rectangle")
dot.node("StackPanel", shape="rectangle")
dot.node("WelcomePanel", shape="rectangle")
dot.node("WinnerPanel", shape="rectangle")
dot.node("Pane", shape="rectangle")
dot.node("BorderPane", shape="rectangle")
dot.node("javafx.scene.layout.StackPane", shape="rectangle")

# Panel inheritance
dot.edge("Pane", "SuperClassPanel")
dot.edge("SuperClassPanel", "GameOver")
dot.edge("SuperClassPanel", "GamePanel")
dot.edge("SuperClassPanel", "GamePanelToolBar")
dot.edge("SuperClassPanel", "WelcomePanel")
dot.edge("SuperClassPanel", "WinnerPanel")
dot.edge("BorderPane", "Icones")
dot.edge("Icones", "LevelIcons")
dot.edge("javafx.scene.layout.StackPane", "StackPanel")

# Sprites
dot.node("Sprite", shape="rectangle")
dot.node("Ball", shape="rectangle")
dot.node("Bonus", shape="rectangle")
dot.node("Brick", shape="rectangle")
dot.node("Laser", shape="rectangle")
dot.node("NormalBrick", shape="rectangle")
dot.node("Paddle", shape="rectangle")
dot.node("PowerUpBrick", shape="rectangle")
dot.node("StrongBrick", shape="rectangle")
dot.node("Tir", shape="rectangle")

# Sprite inheritance
dot.edge("Sprite", "Ball")
dot.edge("Sprite", "Bonus")
dot.edge("Sprite", "Brick")
dot.edge("Sprite", "Laser")
dot.edge("Sprite", "Paddle")
dot.edge("Sprite", "Tir")
dot.edge("Brick", "NormalBrick")
dot.edge("Brick", "PowerUpBrick")
dot.edge("Brick", "StrongBrick")

# Render the graph
file_path = "D:\\upcite\\pre-pro\\casse-briques\\Class_Design_Diagram"
dot.render(file_path, format="png", cleanup=True)

file_path + ".png"
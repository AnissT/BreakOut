package panels;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

import CollisionHandler.SoundLauncher;
import Level.LevelData;
import Main.GameScene;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.text.Text;


/**
 * Classe représentant le panneau d'accueil du jeu.
 * Affiche une image de bienvenue, des icônes de sélection de niveau et un
 * bouton pour démarrer le jeu.
 */
public class WelcomePanel extends SuperClassPanel {

    // Variable pour stocker le niveau sélectionné
    private int seleceted_level;

    // Getter pour obtenir le niveau sélectionné
    public int getSeleceted_level() {
        return seleceted_level;
    }

    // Setter pour définir le niveau sélectionné
    public void setSeleceted_level(int seleceted_level) {
        this.seleceted_level = seleceted_level;
    }

    // TODO LATER in the 3 release : variable pour gérer le mode sélectionné (non
    // implémentée)
    protected boolean isDuo;

	public boolean isDuo() {
        return isDuo;
    }

    /**
     * Constructeur du panneau d'accueil.
     * Initialise les icônes de sélection de mode de jeu, les niveaux et les
     * boutons.
     */
    public WelcomePanel() {
        // Appelle le constructeur de la classe parente (SuperClassPanel) avec l'image
        // de fond et l'identifiant
        super(null, "Welcome");

        try {
            // Création des icônes représentant les modes de jeu
			isDuo = false;
            Icones iconeSolo = new Icones(100, 100, 100, 100, "/graphics/joueur_solo.png"); // Icône solo
            Icones iconeDuo = new Icones(100, 100, 100, 100, "/graphics/joueur_duo.png"); // Icône duo
			iconeSolo.setOnMouseClicked(event -> isDuo = false);
			iconeDuo.setOnMouseClicked(event -> isDuo = true);

            HBox hbox = new HBox(iconeSolo, iconeDuo); // Mise en boîte horizontale des icônes
            hbox.setSpacing(150); // Espacement entre les icônes
            hbox.setLayoutX(325); // Position X des icônes
            hbox.setLayoutY(50); // Position Y des icônes

            // Création de la boîte pour les icônes de niveaux
            HBox boxlevel = new HBox(35); // Espace entre les icônes de niveaux
            boxlevel.setLayoutX(20); // Position X des icônes de niveaux
            boxlevel.setLayoutY(250); // Position Y des icônes de niveaux

            // Ajout des icônes de niveaux (1 à 9)
            for (int i = 1; i < 10; i++) {
                LevelIcons levelIcons = new LevelIcons(0, 0, 70, 70, "/graphics/levelIcon.png", i); // Crée l'icône de
                                                                                                    // niveau
                boxlevel.getChildren().add(levelIcons); // Ajoute l'icône au conteneur de niveaux

                // Ajoute un gestionnaire d'événements pour la sélection d'un niveau
                int levelnumber = i;
                levelIcons.setOnMouseClicked(e -> {
                    seleceted_level = levelnumber; // Définit le niveau sélectionné
                    System.out.println(seleceted_level); // Affiche le niveau sélectionné dans la console
                });
            }

            // Ajout des icônes et de la boîte des niveaux au panneau
            getChildren().addAll(hbox, boxlevel);
        } catch (Exception e) {
            e.printStackTrace(); // Gère les exceptions en cas d'erreur dans la création des icônes
        }

        // Création des boutons pour démarrer le jeu et générer un niveau personnalisé
        Button btn = new Button("Start the game"); // Bouton pour démarrer le jeu
        Button highScoresButton = new Button("High Scores"); // Bouton pour afficher les scores
        Button myownlevel = new Button("Generer mon level"); // Bouton pour générer un niveau personnalisé
        HBox hBox = new HBox(35, btn, myownlevel, highScoresButton); // Boîte horizontale pour contenir les boutons
        btn.setId("Start_the_game"); // Identifiant CSS pour le bouton de démarrage
        myownlevel.setId("myownlevel"); // Identifiant CSS pour le bouton de génération de niveau
        hBox.setLayoutX(200); // Position X des boutons
        hBox.setLayoutY(350); // Position Y des boutons
        this.getChildren().add(hBox); // Ajoute la boîte des boutons au panneau
        highScoresButton.setId("Start_the_game");
        highScoresButton.setOnAction(event -> showHighScores());

        

        // Add a button to select a level file
        Button selectLevelFileButton = new Button("Play My own level"); // Button for selecting a level file
        selectLevelFileButton.setId("Select_Level_File"); // CSS identifier for the select level button
        hBox.getChildren().add(selectLevelFileButton); // Add the new button to the existing button box

        // Set action for the "Select Level File" button
        selectLevelFileButton.setOnAction(event -> {
            // Open a file chooser for the user to select a level file
            javafx.stage.FileChooser fileChooser = new javafx.stage.FileChooser();
            fileChooser.setTitle("Select Level File");
            // Set the initial directory to the "level/" folder
            fileChooser.setInitialDirectory(new java.io.File(LevelData.LEVEL_PATH));
            // Filter to only show level files (e.g., .lvl or similar)
            fileChooser.getExtensionFilters()
                    .add(new javafx.stage.FileChooser.ExtensionFilter("Level Files", "*.json"));
            java.io.File selectedFile = fileChooser.showOpenDialog(null);

            if (selectedFile != null) {
                System.out.println("Selected file: " + selectedFile.getAbsolutePath()); // Log the selected file path
                // Logic to load and start the game with the selected level file
                try {
                    // Replace with your own logic to load the level file
                    getStackPanel().changeWelcomeTogame(selectedFile.getAbsolutePath());
                    System.out.println("Level loaded successfully: " + seleceted_level);
                } catch (Exception e) {
                    Alert alert = new Alert(AlertType.ERROR);
                    alert.setContentText("Failed to load the level file. Please check the file format.");
                    alert.show();
                    e.printStackTrace();
                }
            } else {
                System.out.println("No file selected."); // Log if no file is selected
            }
        });

        // Action à réaliser lorsque le bouton "Start the game" est cliqué
        btn.setOnAction(event -> {
            btn.requestFocus(); // Demande le focus pour le bouton
            System.out.println("boutton clique "); // Affiche un message dans la console
            if (seleceted_level == 0) {
                try {
                    Alert alert = new Alert(AlertType.WARNING);
                    alert.setContentText("Veuillez selectionner un niveau pour commencer le jeu");
                    alert.show();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                getStackPanel().changeWelcomeTogame();
            }
        });

        // Action à réaliser lorsque le bouton "Generer mon level" est cliqué
        myownlevel.setOnAction(event -> {
            btn.requestFocus(); // Demande le focus pour le bouton
            GameScene.launchLevelEditor();
            System.out.println("le boutton de level est clique"); // Affiche un message dans la console
        });
    }

    private void showHighScores() {
        List<String[]> scores = readHighScoresFromFile("highscore.txt"); // 
    
        // Affichage d'une fenêtre contenant les scores
        Stage stage = new Stage();
        VBox vbox = new VBox(10);
        
    
        Text title = new Text("High Scores : ");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
    
        VBox scoresContainer = new VBox(5);
        for (String[] scoreData : scores) {
            Text scoreText = new Text(scoreData[0] + "   -   " + scoreData[1] + " points   -   " + scoreData[2]);
            scoreText.setStyle("-fx-font-size: 14px;");
            scoresContainer.getChildren().add(scoreText);
        }
    
        vbox.getChildren().addAll(title, scoresContainer);
    
        Scene scene = new Scene(vbox, 400, 300);
        stage.setScene(scene);
        stage.setTitle("High Scores : ");
        stage.show();
    }
    
    private List<String[]> readHighScoresFromFile(String fileName) {
        List<String[]> scores = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("      ");
                if (parts.length == 3) {
                    String name = parts[0].trim();
                    String score = parts[1].trim();
                    String date = parts[2].trim();
    
                    // Ajout du score et des informations dans la liste, y compris les scores nuls
                    scores.add(new String[]{name, score, date});
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    
        // Trie les scores du plus élevé au moins élevé
        scores.sort((a, b) -> Integer.compare(Integer.parseInt(b[1]), Integer.parseInt(a[1])));
        return scores;
    }
    
    

}

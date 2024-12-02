package panels;

import CollisionHandler.SoundLauncher;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;

/**
 * Classe représentant le panneau d'accueil du jeu.
 * Affiche une image de bienvenue et un bouton pour démarrer le jeu.
 */
public class WelcomePanel extends SuperClassPanel {
    // Constructeur du panneau d'accueil
    private int seleceted_level;

    public int getSeleceted_level() {
        return seleceted_level;
    }

    public void setSeleceted_level(int seleceted_level) {
        this.seleceted_level = seleceted_level;
    }

    // TODO LATER in the 3 release
    protected boolean seleceted_mode;

    public WelcomePanel() {
        super(null, "Welcome");
        // Appelle le constructeur de la classe parente avec l'image de fond et
        // l'identifiant
        try {

            Icones icones = new Icones(100, 100, 100, 100, "/graphics/joueur_solo.png");
            Icones icones1 = new Icones(100, 100, 100, 100, "/graphics/joueur_duo.png");
            HBox hbox = new HBox(icones, icones1);
            hbox.setSpacing(150);
            hbox.setLayoutX(325);
            hbox.setLayoutY(50);
            HBox boxlevel = new HBox(35);
            boxlevel.setLayoutX(20);
            boxlevel.setLayoutY(250);
            for (int i = 1; i < 10; i++) {
                LevelIcons levelIcons = new LevelIcons(0, 0, 70, 70, "/graphics/levelIcon.png", i);
                boxlevel.getChildren().add(levelIcons);
                int levelnumber = i;
                levelIcons.setOnMouseClicked(e -> {
                    seleceted_level = levelnumber;
                    System.out.println(seleceted_level);
                });
            }
            getChildren().addAll(hbox, boxlevel);
        } catch (Exception e) {
            e.printStackTrace();
        }
        // Création d'un bouton pour démarrer le jeu
        Button btn = new Button("Start the game");
        Button myownlevel = new Button("Generer mon level");
        HBox hBox = new HBox(100, btn, myownlevel);
        btn.setId("Start_the_game"); // Identifiant CSS pour le bouton
        myownlevel.setId("myownlevel");
        hBox.setLayoutX(100); // Position X du bouton
        hBox.setLayoutY(350); // Position Y du bouton
        this.getChildren().add(hBox);

        // Action à réaliser lorsque le bouton est cliqué
        btn.setOnAction(event -> {
            System.out.println("boutton clique ");
            this.getStackPanel().changeWelcomeTogame(); // Change le panneau d'accueil pour le panneau de jeu

        });
        myownlevel.setOnAction(event -> {
            System.out.println("le boutton de level est clique");
            this.generateLevel();
        });
    }

    private void generateLevel() {
        String LEVEL_FILE_PATH = "app/build/libs/app.jar";
        String MAIN_CLASS = "Level.LevelEditor";
        ProcessBuilder processBuilder = new ProcessBuilder("java", "-cp", LEVEL_FILE_PATH, MAIN_CLASS);
        try {
            Process process = processBuilder.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

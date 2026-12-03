package scene;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SceneManager {

    public static Stage stage;
    private static Scene mainScene;

    public static void setStage(Stage primaryStage) {
        stage = primaryStage;
    }

    public static void switchPage(String fxmlFile) {
        if (stage == null) {
            throw new IllegalStateException("Stage has not been initialized. Call SceneManager.setStage(primaryStage) first.");
        }

        try {
            boolean wasMaximized = stage.isMaximized();
            boolean wasFullScreen = stage.isFullScreen();

            FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource(fxmlFile));
            Parent parent = loader.load();

            if (mainScene == null) {
                mainScene = new Scene(parent);
                stage.setScene(mainScene);
            } else {
                // අලුත් Scene එකක් හදන්නේ නැතුව root node එක විතරක් මාරු කරනවා
                mainScene.setRoot(parent);
                if (stage.getScene() != mainScene) {
                    stage.setScene(mainScene);
                }
            }

            // Full screen හෝ Maximized තත්ත්වය දිගටම තියාගන්නවා
            if (wasFullScreen) {
                stage.setFullScreen(true);
            } else if (wasMaximized) {
                stage.setMaximized(true);
            }

            stage.show();

        } catch (IOException e) {
            throw new RuntimeException("Failed to load FXML: " + fxmlFile, e);
        }
    }
}
package io.github.campones76.rentalcarmanagementsystem;

import io.github.campones76.rentalcarmanagementsystem.util.NotificationBuilderUtil;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyCombination;
import javafx.stage.Stage;

public class MainApp extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws Exception {
        /*var builder = Toast.builder();
        builder.title("My Title");
        builder.content("Some content");

        builder.toast();*/
        /*String title = "Notification System Test";
        String message = "TESTE";
        String iconPath = ""; // Ensure this path is correct for your project
        NotificationBuilderUtil.showNotification(title, message, iconPath);*/

        primaryStage = stage;
        primaryStage.setWidth(900);
        primaryStage.setHeight(600);
        primaryStage.setTitle("CarRentalGO");

        // Set initial scene to avoid null error when changing root
        Scene initialScene = new Scene(new Parent() {
            @Override
            public void layoutChildren() {
                // Empty layout to set an initial scene
            }
        });
// Only apply the full-screen fix on macOS
        if (isMacOS()) {

            // Set up full-screen mode for macOS
            primaryStage.setFullScreen(true);  // Start in full-screen mode
            primaryStage.setFullScreenExitHint("");  // Optional: disable the default exit hint
            primaryStage.setFullScreenExitKeyCombination(KeyCombination.NO_MATCH);  // Prevent exit with escape
        }

        // Load the home page initially
        loadPage("HomeView");
        primaryStage.show(); // Makes sure to show the stage after setting the scene

    }

    /*public static void loadPage(String pageName) {
        try {
            // Get the current full-screen state before changing the scene (for macOS only)
            boolean isFullScreen = isMacOS() && primaryStage.isFullScreen();

            FXMLLoader loader = new FXMLLoader(MainApp.class.getResource("/view/" + pageName + ".fxml"));
            Parent root = loader.load();
            primaryStage.setScene(new Scene(root));

            // Restore the full-screen state (for macOS only)
            if (isMacOS()) {
                primaryStage.setFullScreen(isFullScreen);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
            */



    public static void loadPage(String pageName) {
        try {
            // Get the current full-screen state before changing the scene (for macOS only)
            boolean isFullScreen = isMacOS() && primaryStage.isFullScreen();

            // Load the new page
            FXMLLoader loader = new FXMLLoader(MainApp.class.getResource("/view/" + pageName + ".fxml"));
            Parent root = loader.load();

            // If the scene is not set yet, create a new scene and set it to primaryStage
            if (primaryStage.getScene() == null) {
                primaryStage.setScene(new Scene(root));
            } else {
                // Set the new root while keeping the current scene
                primaryStage.getScene().setRoot(root);
            }

            // Restore the full-screen state (for macOS only)
            if (isMacOS()) {
                primaryStage.setFullScreen(isFullScreen);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static boolean isMacOS() {
        // Check if the operating system is macOS
        String osName = System.getProperty("os.name").toLowerCase();
        return osName.contains("mac");
    }

    public static void main(String[] args) {
        System.out.println("Starting CarRentalGO...");
        launch(args);
        System.out.println("CarRentalGO stoped!");
    }
}

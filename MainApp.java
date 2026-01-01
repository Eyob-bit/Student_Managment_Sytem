package attendance;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {
    
    private static Stage primaryStage;
    
    @Override
    public void start(Stage stage) throws Exception {
        primaryStage = stage;
        
        // Initialize database
        services.DatabaseService.initialize();
        
        // Show login screen
        showLoginScreen();
        
        primaryStage.setTitle("University Attendance System");
        primaryStage.setResizable(false);
        primaryStage.show();
    }
    
    public static void showLoginScreen() {
        try {
            FXMLLoader loader = new FXMLLoader(
                MainApp.class.getResource("views/login.fxml")
            );
            Parent root = loader.load();
            Scene scene = new Scene(root, 900, 550);
            
            // Add CSS
            scene.getStylesheets().add(
                MainApp.class.getResource("resources/style.css").toExternalForm()
            );
            
            primaryStage.setScene(scene);
            primaryStage.centerOnScreen();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void showAdminDashboard() {
        try {
            FXMLLoader loader = new FXMLLoader(
                MainApp.class.getResource("views/admin-dashboard.fxml")
            );
            Parent root = loader.load();
            Scene scene = new Scene(root, 1200, 700);
            
            // Add CSS
            scene.getStylesheets().add(
                MainApp.class.getResource("resources/style.css").toExternalForm()
            );
            
            primaryStage.setScene(scene);
            primaryStage.setResizable(true);
            primaryStage.centerOnScreen();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static Stage getPrimaryStage() {
        return primaryStage;
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
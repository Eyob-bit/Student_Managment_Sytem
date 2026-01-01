package attendance.utils;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.stage.Modality;
import java.util.Optional;

public class AlertUtil {
    
    public static void showSuccess(String title, String message) {
        showAlert(AlertType.INFORMATION, title, "✅ " + message);
    }
    
    public static void showError(String title, String message) {
        showAlert(AlertType.ERROR, title, "❌ " + message);
    }
    
    public static void showWarning(String title, String message) {
        showAlert(AlertType.WARNING, title, "⚠️ " + message);
    }
    
    public static void showInfo(String title, String message) {
        showAlert(AlertType.INFORMATION, title, "ℹ️ " + message);
    }
    
    private static void showAlert(AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.initModality(Modality.APPLICATION_MODAL);
        alert.showAndWait();
    }
    
    public static boolean showConfirmation(String title, String message) {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.initModality(Modality.APPLICATION_MODAL);
        
        Optional<ButtonType> result = alert.showAndWait();
        return result.isPresent() && result.get() == ButtonType.OK;
    }
}
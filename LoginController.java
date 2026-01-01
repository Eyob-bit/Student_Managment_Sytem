package attendance.controllers;

import attendance.MainApp;
import attendance.services.AuthService;
import attendance.utils.AlertUtil;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import java.net.URL;
import java.util.ResourceBundle;

public class LoginController implements Initializable {
    
    @FXML private TextField txtUsername;
    @FXML private PasswordField txtPassword;
    @FXML private ComboBox<String> cmbUserType;
    @FXML private Button btnLogin;
    @FXML private ProgressIndicator progressIndicator;
    @FXML private Hyperlink linkForgotPassword;
    
    private AuthService authService;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        authService = new AuthService();
        
        // Setup user types
        cmbUserType.getItems().addAll("ADMIN", "FACULTY", "STUDENT");
        cmbUserType.getSelectionModel().selectFirst();
        
        // Setup event handlers
        setupEventHandlers();
        
        // Hide progress indicator
        progressIndicator.setVisible(false);
    }
    
    private void setupEventHandlers() {
        // Enter key navigation
        txtUsername.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ENTER) txtPassword.requestFocus();
        });
        
        txtPassword.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ENTER) handleLogin();
        });
        
        // Login button
        btnLogin.setOnAction(e -> handleLogin());
        
        // Forgot password link
        linkForgotPassword.setOnAction(e -> {
            AlertUtil.showInfo("Password Recovery", 
                "Contact system administrator:\nadmin@university.edu\nPhone: (123) 456-7890");
        });
    }
    
    private void handleLogin() {
        String username = txtUsername.getText().trim();
        String password = txtPassword.getText();
        String userType = cmbUserType.getValue();
        
        // Validation
        if (username.isEmpty() || password.isEmpty()) {
            AlertUtil.showError("Error", "Please enter username and password");
            return;
        }
        
        // Show loading
        setLoading(true);
        
        // Perform authentication in background thread
        new Thread(() -> {
            try {
                // Simulate network delay
                Thread.sleep(800);
                
                boolean authenticated = authService.authenticate(username, password, userType);
                
                // Update UI on JavaFX thread
                javafx.application.Platform.runLater(() -> {
                    setLoading(false);
                    
                    if (authenticated) {
                        AlertUtil.showSuccess("Success", "Welcome, " + username + "!");
                        
                        // Navigate to appropriate dashboard
                        if ("ADMIN".equals(userType)) {
                            MainApp.showAdminDashboard();
                        } else {
                            AlertUtil.showInfo("Coming Soon", 
                                userType + " dashboard is under development");
                        }
                    } else {
                        AlertUtil.showError("Login Failed", 
                            "Invalid username or password");
                        txtPassword.clear();
                        txtPassword.requestFocus();
                    }
                });
                
            } catch (Exception e) {
                javafx.application.Platform.runLater(() -> {
                    setLoading(false);
                    AlertUtil.showError("Error", "Login failed: " + e.getMessage());
                });
            }
        }).start();
    }
    
    private void setLoading(boolean loading) {
        progressIndicator.setVisible(loading);
        btnLogin.setDisable(loading);
        txtUsername.setDisable(loading);
        txtPassword.setDisable(loading);
        cmbUserType.setDisable(loading);
    }
}
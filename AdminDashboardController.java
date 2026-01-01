package attendance.controllers;

import attendance.MainApp;
import attendance.models.Student;
import attendance.services.StudentService;
import attendance.utils.AlertUtil;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import java.net.URL;
import java.util.ResourceBundle;

public class AdminDashboardController implements Initializable {
    
    @FXML private Label lblWelcome;
    @FXML private Label lblTotalStudents;
    @FXML private Label lblTotalCourses;
    @FXML private Label lblTodayAttendance;
    
    @FXML private TableView<Student> tblStudents;
    @FXML private TableColumn<Student, String> colStudentId;
    @FXML private TableColumn<Student, String> colName;
    @FXML private TableColumn<Student, String> colEmail;
    @FXML private TableColumn<Student, String> colDepartment;
    
    @FXML private TextField txtSearch;
    @FXML private Button btnRefresh;
    @FXML private Button btnAddStudent;
    @FXML private Button btnEditStudent;
    @FXML private Button btnDeleteStudent;
    
    private StudentService studentService;
    private ObservableList<Student> studentList;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        studentService = new StudentService();
        studentList = FXCollections.observableArrayList();
        
        // Initialize table columns
        setupTableColumns();
        
        // Load data
        loadStudents();
        updateStatistics();
        
        // Setup event handlers
        setupEventHandlers();
        
        lblWelcome.setText("Welcome, Administrator!");
    }
    
    private void setupTableColumns() {
        colStudentId.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colDepartment.setCellValueFactory(new PropertyValueFactory<>("department"));
        
        // Set column widths
        colStudentId.setPrefWidth(120);
        colName.setPrefWidth(200);
        colEmail.setPrefWidth(250);
        colDepartment.setPrefWidth(150);
    }
    
    private void setupEventHandlers() {
        // Search functionality
        txtSearch.textProperty().addListener((observable, oldValue, newValue) -> {
            filterStudents(newValue);
        });
        
        // Button actions
        btnRefresh.setOnAction(e -> {
            loadStudents();
            updateStatistics();
            txtSearch.clear();
            AlertUtil.showSuccess("Refreshed", "Data refreshed successfully");
        });
        
        btnAddStudent.setOnAction(e -> {
            AlertUtil.showInfo("Add Student", 
                "Student registration form will open here");
        });
        
        btnEditStudent.setOnAction(e -> {
            Student selected = tblStudents.getSelectionModel().getSelectedItem();
            if (selected != null) {
                AlertUtil.showInfo("Edit Student", 
                    "Editing: " + selected.getName() + " (" + selected.getStudentId() + ")");
            } else {
                AlertUtil.showWarning("No Selection", "Please select a student to edit");
            }
        });
        
        btnDeleteStudent.setOnAction(e -> deleteSelectedStudent());
        
        // Double-click to edit
        tblStudents.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                Student selected = tblStudents.getSelectionModel().getSelectedItem();
                if (selected != null) {
                    AlertUtil.showInfo("Student Details", 
                        "Name: " + selected.getName() + 
                        "\nID: " + selected.getStudentId() +
                        "\nEmail: " + selected.getEmail() +
                        "\nDepartment: " + selected.getDepartment());
                }
            }
        });
    }
    
    private void loadStudents() {
        try {
            studentList.setAll(studentService.getAllStudents());
            tblStudents.setItems(studentList);
        } catch (Exception e) {
            AlertUtil.showError("Error", "Failed to load students: " + e.getMessage());
        }
    }
    
    private void updateStatistics() {
        try {
            int studentCount = studentService.getStudentCount();
            lblTotalStudents.setText(String.valueOf(studentCount));
            
            // Sample data (replace with actual data later)
            lblTotalCourses.setText("12");
            lblTodayAttendance.setText("85%");
            
        } catch (Exception e) {
            System.out.println("Error updating statistics: " + e.getMessage());
        }
    }
    
    private void filterStudents(String searchText) {
        if (searchText == null || searchText.trim().isEmpty()) {
            loadStudents();
            return;
        }
        
        ObservableList<Student> filteredList = FXCollections.observableArrayList(
            studentService.searchStudents(searchText)
        );
        tblStudents.setItems(filteredList);
    }
    
    private void deleteSelectedStudent() {
        Student selected = tblStudents.getSelectionModel().getSelectedItem();
        if (selected == null) {
            AlertUtil.showWarning("No Selection", "Please select a student to delete");
            return;
        }
        
        boolean confirm = AlertUtil.showConfirmation(
            "Delete Student", 
            "Are you sure you want to delete " + selected.getName() + "?\nThis action cannot be undone."
        );
        
        if (confirm) {
            try {
                boolean success = studentService.deleteStudent(selected.getId());
                if (success) {
                    loadStudents();
                    updateStatistics();
                    AlertUtil.showSuccess("Success", "Student deleted successfully");
                } else {
                    AlertUtil.showError("Error", "Failed to delete student");
                }
            } catch (Exception e) {
                AlertUtil.showError("Error", "Failed to delete: " + e.getMessage());
            }
        }
    }
    
    @FXML
    private void handleLogout() {
        boolean confirm = AlertUtil.showConfirmation(
            "Logout", 
            "Are you sure you want to logout?"
        );
        
        if (confirm) {
            MainApp.showLoginScreen();
        }
    }
    
    @FXML
    private void handleExit() {
        boolean confirm = AlertUtil.showConfirmation(
            "Exit Application", 
            "Are you sure you want to exit?"
        );
        
        if (confirm) {
            System.exit(0);
        }
    }
}
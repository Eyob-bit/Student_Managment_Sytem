package attendance.models;

public class User {
    private int id;
    private String username;
    private String password;
    private String userType;
    private String email;
    
    public User() {}
    
    public User(int id, String username, String password, String userType, String email) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.userType = userType;
        this.email = email;
    }
    
    // Getters
    public int getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getUserType() { return userType; }
    public String getEmail() { return email; }
    
    // Setters
    public void setId(int id) { this.id = id; }
    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
    public void setUserType(String userType) { this.userType = userType; }
    public void setEmail(String email) { this.email = email; }
}
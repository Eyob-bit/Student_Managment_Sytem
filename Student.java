package attendance.models;

public class Student {
    private int id;
    private String studentId;
    private String name;
    private String email;
    private String department;
    
    public Student() {}
    
    public Student(int id, String studentId, String name, String email, String department) {
        this.id = id;
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.department = department;
    }
    
    // Getters
    public int getId() { return id; }
    public String getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getDepartment() { return department; }
    
    // Setters
    public void setId(int id) { this.id = id; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setDepartment(String department) { this.department = department; }
    
    @Override
    public String toString() {
        return name + " (" + studentId + ")";
    }
}
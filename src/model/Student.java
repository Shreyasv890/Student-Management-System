package model;

public class Student {

    private int id;
    private String name;
    private String course;
    private String phone;
    private String email;
    private int marks;

    // 🔹 Default constructor (VERY IMPORTANT)
    public Student() {
    }

    // 🔹 Parameterized constructor
    public Student(String name, String course, String phone, String email) {
        this.name = name;
        this.course = course;
        this.phone = phone;
        this.email = email;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public int getMarks() { return marks;}
    public void setMarks(int marks) {this.marks = marks;}

}

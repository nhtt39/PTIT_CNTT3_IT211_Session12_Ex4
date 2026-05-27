package btvn.it211_ss12_ex4.model;

public class Student {
    private Long id;
    private String studentCode;
    private String fullName;
    private String major;
    private Double gpa;

    public Student() {
    }

    public Student(Long id, String studentCode, String fullName, String major, Double gpa) {
        this.id = id;
        this.studentCode = studentCode;
        this.fullName = fullName;
        this.major = major;
        this.gpa = gpa;
    }

    public Long getId() {
        return id;
    }

    public String getStudentCode() {
        return studentCode;
    }

    public String getFullName() {
        return fullName;
    }

    public String getMajor() {
        return major;
    }

    public Double getGpa() {
        return gpa;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public void setGpa(Double gpa) {
        this.gpa = gpa;
    }
}
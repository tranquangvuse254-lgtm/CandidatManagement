/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author apple
 */
public class Intern extends Candidate {
    
    private String majors;
    private String semester;
    private String universityName;

    public Intern( String candiadateID, String firstName, String lastName, String birthOfDate, String address, String phone, String email, int cnadidateType, String majors, String semester, String universityName) {
        super(candiadateID, firstName, lastName, birthOfDate, address, phone, email, cnadidateType);
        this.majors = majors;
        this.semester = semester;
        this.universityName = universityName;
    }

    public String getMajors() {
        return majors;
    }

    public void setMajors(String majors) {
        this.majors = majors;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public String getUniversityName() {
        return universityName;
    }

    public void setUniversityName(String universityName) {
        this.universityName = universityName;
    }
    
    
    
}

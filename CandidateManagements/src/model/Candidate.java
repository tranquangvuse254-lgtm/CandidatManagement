/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author apple
 */
public class Candidate {

    private String candiadateID;
    private String firstName;
    private String lastName;
    private String birthOfDate;
    private String address;
    private String phone;
    private String email;
    private int cnadidateType;

    public Candidate() {
    }

    public Candidate(String candiadateID, String firstName, String lastName, String birthOfDate, String address, String phone, String email, int cnadidateType) {
        this.candiadateID = candiadateID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthOfDate = birthOfDate;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.cnadidateType = cnadidateType;
    }

    public String getCandiadateID() {
        return candiadateID;
    }

    public void setCandiadateID(String candiadateID) {
        this.candiadateID = candiadateID;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getBirthOfDate() {
        return birthOfDate;
    }

    public void setBirthOfDate(String birthOfDate) {
        this.birthOfDate = birthOfDate;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getCnadidateType() {
        return cnadidateType;
    }

    public void setCnadidateType(int cnadidateType) {
        this.cnadidateType = cnadidateType;
    }
    
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author apple
 */
public class Experience extends Candidate {
    private int explnYear;
    private String proSkill;

    public Experience() {
        super();
    }

    public Experience( String candiadateID, String firstName, String lastName, String birthOfDate, String address, String phone, String email, int cnadidateType, int explnYear, String proSkill) {
        super(candiadateID, firstName, lastName, birthOfDate, address, phone, email, cnadidateType);
        this.explnYear = explnYear;
        this.proSkill = proSkill;
    }

    public int getExplnYear() {
        return explnYear;
    }

    public void setExplnYear(int explnYear) {
        this.explnYear = explnYear;
    }

    public String getProSkill() {
        return proSkill;
    }

    public void setProSkill(String proSkill) {
        this.proSkill = proSkill;
    }
    
}

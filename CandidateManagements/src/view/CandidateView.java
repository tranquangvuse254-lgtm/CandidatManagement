/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import java.util.List;
import utils.Validation;
import model.*;

/**
 *
 * @author apple
 */
public class CandidateView {

    private final CandidateService service;

    public CandidateView(CandidateService service) {
        this.service = service;
    }

    public int displayMenu() {

        System.out.println();
        System.out.println("FRUIT SHOP SYSTEM");
        System.out.println("1. Experience");
        System.out.println("2. Fresher");
        System.out.println("3. Intership");
        System.out.println("4. Search");
        System.out.println("5. Exit");
        return Validation.inputInt("Enter your choice: ", 1, 5);
    }

    public Candidate inputCandidate() {
        while (true) {
            String id = Validation.inputString("Enter id: ");
            if (service.checkisDuplicateID(id)) {
                message("Duplicaiton ID");
                continue;
            }
            String firstName = Validation.inputString("Enter first name;");
            String lastName = Validation.inputString("Enter last name: ");
            String bod = Validation.inputDate("Enter date: ");
            String address = Validation.inputString("Enter address: ");
            String phone = Validation.inputPhone("Enter your phone: ");
            String email = Validation.inputEmail("Enter your email: ");

            return new Candidate(id, firstName, lastName, bod, address, phone, email, -1);
        }
    }

    public Experience inputExperience() {
        Candidate candidate = inputCandidate();

        int yearOfExperience = Validation.inputYearExperience("Enter your year of experience: ");
        String proSkill = Validation.inputString("Enter Professional Skill:  ");

        return new Experience(candidate.getCandiadateID(),
                candidate.getFirstName(),
                candidate.getLastName(),
                candidate.getBirthOfDate(),
                candidate.getAddress(),
                candidate.getPhone(),
                candidate.getEmail(),
                0,
                yearOfExperience,
                proSkill);
    }

    public Fresher inputFresher() {
        Candidate candidate = inputCandidate();
        String graduationDate = Validation.inputDate("Enter graduation date: ");
        String graduationRank = Validation.inputRankOfGraduation("Enter rank: ");
        String education = Validation.inputString("Enter education: ");

        return new Fresher(candidate.getCandiadateID(),
                candidate.getFirstName(),
                candidate.getLastName(),
                candidate.getBirthOfDate(),
                candidate.getAddress(),
                candidate.getPhone(),
                candidate.getEmail(),
                1,
                graduationDate,
                graduationRank,
                education);
    }

    public Intern inputIntern() {
        Candidate candidate = inputCandidate();
        String major = Validation.inputString("Enter your major: ");
        String semester = Validation.inputString("Enter semester: ");
        String universityName = Validation.inputString("Enter university Name: ");
        return new Intern(candidate.getCandiadateID(),
                candidate.getFirstName(),
                candidate.getLastName(),
                candidate.getBirthOfDate(),
                candidate.getAddress(),
                candidate.getPhone(),
                candidate.getEmail(),
                2,
                major,
                semester,
                universityName
        );
    }

    public void getName(List<Candidate> list, String title) {

        System.out.println("===========" + title + "============");

        for (Candidate candidate : list) {
            System.out.println(candidate.getFirstName() + " " + candidate.getLastName());
        }
    }

    public void getInfor(List<Candidate> list) {
        System.out.println("The candidates found: ");

        for (Candidate candidate : list) {
            System.out.printf("%s | %s | %s | %s | %s | %d |",
                    candidate.getFirstName() + " " + candidate.getLastName(),
                    candidate.getBirthOfDate(),
                    candidate.getAddress(),
                    candidate.getPhone(),
                    candidate.getEmail(),
                    candidate.getCnadidateType());
        }
    }

    public String inputSearchName() {
        return Validation.inputString("Enter name to search: ");
    }

    public int inputSearchType() {
        return Validation.inputInt("Enter ( 0 - 2 ) to search type: ", 0, 2);
    }

    public boolean askContinue() {
        return Validation.inputYN("Enter Y or N: ");
    }

    public void message(String message) {
        System.out.println(message);
    }

}

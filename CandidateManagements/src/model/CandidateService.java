/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author apple
 */
public class CandidateService {

    private final List<Candidate> candidateList = new ArrayList<>();

    public boolean checkisDuplicateID(String id) {

        boolean check = false;

        for (Candidate candidate : candidateList) {
            if (candidate.getCandiadateID().equalsIgnoreCase(id)) {
                check = true;
                break;
            }
        }
        return check;
    }

    public boolean inputCeateCandidate(Candidate candidate) {
        boolean check = false;

        if (!checkisDuplicateID(candidate.getCandiadateID())) {
            check = true;
            candidateList.add(candidate);

        }
        return check;
    }

    public List<Candidate> search(String name, int type) {
        List<Candidate> foundList = new ArrayList<>();

        for (Candidate candidate : candidateList) {
            if (candidate.getCnadidateType() == type
                    && (candidate.getFirstName().toLowerCase().contains(name)
                    || candidate.getLastName().toLowerCase().contains(name))) {
                foundList.add(candidate);
            }
        }
        return foundList;
    }

    public List<Candidate> getType(int type) {
        List<Candidate> foundList = new ArrayList<>();

        for (Candidate candidate : candidateList) {
            if (candidate.getCnadidateType() == type) {
                foundList.add(candidate);
            }
        }
        return foundList;
    }

}

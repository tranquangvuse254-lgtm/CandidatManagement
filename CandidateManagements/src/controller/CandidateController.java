/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import view.CandidateView;
import model.*;

/**
 *
 * @author apple
 */
public class CandidateController {
    
    private final CandidateService service = new CandidateService();
    private final CandidateView view = new CandidateView(service);
    
    public void run() {
        while (true) {

            int choice = view.displayMenu();

            switch (choice) {

                case 1:
                    Experience();
                    break;

                case 2:
                    Fresher();
                    break;

                case 3:
                    Intership();
                    break;
                
                case 4:
                    Searching();
                    break;

                case 5:
                    view.message("Exit successful!");
                    return;
            }
        }
    }

    private void Experience() {
        do {            
            if(service.inputCeateCandidate(view.inputExperience())) {
                view.message("Create successful!");
            }
            else 
                view.message("Duplication id!");
        } while (view.askContinue());
        view. getName(service.getType(0), "EXPERIENCE CANDIDATE");
    }

    private void Fresher() {
        do {            
            if(service.inputCeateCandidate(view.inputFresher())) {
                view.message("Create successful");
            }
            else 
                view.message("Duplication id");
        } while (view.askContinue());
        view.getName(service.getType(1), "FRESHER CANDIDATE");
    }

    private void Intership() {
        do {            
            if(service.inputCeateCandidate(view.inputIntern())) {
                view.message("Create successful");
            }
            else 
                view.message("Duplication id");
        } while (view.askContinue());
        view.getName(service.getType(2), "INTERN CANDIDATE");
    }

    private void Searching() {
        
         view.getName(service.getType(0), "EXPERIENCE CANDIDATE");
        view.getName(service.getType(1), "FRESHER CANDIDATE");
        view.getName(service.getType(2), "INTERN CANDIDATE");
        
        view.getInfor(service.search(view.inputSearchName(), view.inputSearchType()));
    }
}

package opg2.gui;

import javafx.application.Application;
import opg2.controller.Controller;
import opg2.model.Company;
import opg2.model.Costumer;
import opg2.model.Employee;

public class ArchitectureApp {

    public static void main(String[] args) {
        initStorage();
        Application.launch(ArchitectureGui.class);
    }

    public static void initStorage() {
        Company ibm = Controller.createCompany("IBM", 37);
        Company amd = Controller.createCompany("AMD", 40);
        Company sled = Controller.createCompany("SLED", 45);
        Controller.createCompany("Vector", 32);

        Employee bob = Controller.createEmployee("Bob Dole", 210, 2001);
        Controller.addEmployeeToCompany(bob, ibm);

        Employee alice = Controller.createEmployee("Alice Schmidt", 250, 2011);
        Controller.addEmployeeToCompany(alice, ibm);

        Employee george = Controller.createEmployee("George Down", 150,1990);
        Controller.addEmployeeToCompany(george, amd);

        Employee rita = Controller.createEmployee("Rita Uphill", 300,2007);
        Controller.addEmployeeToCompany(rita, sled);

        Controller.createEmployee("John Doe", 100,1991);

        Costumer jane = Controller.createCostumer("Jane Jensen");
        Controller.addCostumerToCompany(jane, ibm);

        Costumer lene = Controller.createCostumer("Lene Christensen");
        Controller.addCostumerToCompany(lene, ibm);
    }
}

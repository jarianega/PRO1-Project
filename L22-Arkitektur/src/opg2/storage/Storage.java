package opg2.storage;

import opg2.model.Company;
import opg2.model.Costumer;
import opg2.model.Employee;

import java.util.ArrayList;

public class Storage {
    private static final ArrayList<Company> companies = new ArrayList<>();
    private static final ArrayList<Employee> employees = new ArrayList<>();
    private static final ArrayList<Costumer> costumers = new ArrayList<>();

    // -------------------------------------------------------------------------

    public static ArrayList<Company> getCompanies() {
        return new ArrayList<>(companies);
    }

    public static void storeCompany(Company company) {
        companies.add(company);
    }

    public static void deleteCompany(Company company) {
        companies.remove(company);
    }

    // -------------------------------------------------------------------------

    public static ArrayList<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }

    public static void storeEmployee(Employee employee) {
        employees.add(employee);
    }

    public static void deleteEmployee(Employee employee) {
        employees.remove(employee);
    }

    // --------------------------------------------------------------------------

    public static ArrayList<Costumer> getCostumers(){
        return new ArrayList<>(costumers);
    }

    public static void storeCostumers(Costumer costumer){
        costumers.add(costumer);
    }

    public static void deleteCostumer(Costumer costumer){
        costumers.remove(costumer);
    }
}

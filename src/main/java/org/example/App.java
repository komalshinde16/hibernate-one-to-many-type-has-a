package org.example;

import dao.EmployeeDao;
import model.Address;
import model.Employee;

import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {
        Address address1 = new Address();

        address1.setCity("London");
        address1.setCountry("United States");
        address1.setState("United States");
        address1.setStreet("London");

        Address adress2 = new Address();
        adress2.setCity("Jammu");
        adress2.setCountry("India");
        adress2.setState("j&k");
        adress2.setStreet("dal lake");


        List<Address> addresses = new ArrayList<Address>();
        addresses.add(address1);
        addresses.add(adress2);


        Employee employee = new Employee();
        employee.setName("SHITAL");
        employee.setSalary(56000);
        employee.setAddresses(addresses);


        EmployeeDao eDao = new EmployeeDao();
        eDao.addEmployee(employee);
    }
}


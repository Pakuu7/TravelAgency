package pl.travelagency.model.employee;

import pl.travelagency.model.client.ClientServiceRecord;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ConsumerServiceEmployee extends Employee {
    private List<Employee> ranking = new ArrayList<>();
    private List<ClientServiceRecord> serviceRecords = new ArrayList<>();

    public ConsumerServiceEmployee(String firstName, String lastName, List<String> emailAddresses, String phoneNumber, BigDecimal salary, int hoursWorkedMonth, EmploymentType employmentType, ContractType contractType) {
        super(firstName, lastName, emailAddresses, phoneNumber, salary, hoursWorkedMonth, employmentType, contractType);
    }

    public void addToRanking(Employee employee) {
        this.ranking.add(employee);
        employee.getRankedBy().add(this);
    }

    public void addServiceRecord(ClientServiceRecord record) {
        this.serviceRecords.add(record);
    }

    public List<Employee> getRanking() {
        return ranking;
    }

    public List<ClientServiceRecord> getServiceRecords() {
        return serviceRecords;
    }

    @Override
    public String toString() {
        return "ConsumerServiceEmployee{" +
                "rankingSize=" + ranking.size() +
                ", serviceRecordsCount=" + serviceRecords.size() +
                '}';
    }
}
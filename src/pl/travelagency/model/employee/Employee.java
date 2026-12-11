package pl.travelagency.model.employee;

import pl.travelagency.model.Person;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public abstract class Employee extends Person {
    private BigDecimal salary;
    private static final BigDecimal minimumSalary = new BigDecimal("4000");
    private int hoursWorkedMonth;
    private EmploymentType employmentType;
    private ContractType contractType;
    private List<ConsumerServiceEmployee> rankedBy = new ArrayList<>();

    public Employee(String firstName, String lastName, List<String> emailAddresses, String phoneNumber, BigDecimal salary, int hoursWorkedMonth, EmploymentType employmentType, ContractType contractType) {
        super(firstName, lastName, emailAddresses, phoneNumber);
        this.salary = salary;
        this.hoursWorkedMonth = hoursWorkedMonth;
        this.employmentType = employmentType;
        this.contractType = contractType;

        if (this.employmentType == null) {
            throw new IllegalArgumentException("Employment type is required");
        }

        if (this.employmentType.equals(EmploymentType.FULL_TIME) && contractType == null) {
            throw new IllegalArgumentException("A full-time employee must have a contract type");
        } else if (this.employmentType.equals(EmploymentType.TEMPORARY) && contractType != null) {
            throw new IllegalArgumentException("A temporary employee cannot have a contract type.");
        }
    }


    public BigDecimal getSalary() {
        return salary;
    }

    public int getHoursWorkedMonth() {
        return hoursWorkedMonth;
    }

    public EmploymentType getEmploymentType() {
        return employmentType;
    }

    public ContractType getContractType() {
        return contractType;
    }

    public List<ConsumerServiceEmployee> getRankedBy() {
        return rankedBy;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "salary=" + salary +
                ", minimumSalary=" + minimumSalary +
                ", hoursWorkedMonth=" + hoursWorkedMonth +
                ", employmentType=" + employmentType +
                ", contractType=" + contractType +
                ", rankedByCount=" + rankedBy.size() +
                '}';
    }
}

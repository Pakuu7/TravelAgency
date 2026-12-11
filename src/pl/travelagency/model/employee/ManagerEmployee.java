package pl.travelagency.model.employee;

import java.math.BigDecimal;
import java.util.List;

public class ManagerEmployee extends Employee {
    private BigDecimal bonusLstMonth;

    public ManagerEmployee(String firstName, String lastName, List<String> emailAddresses, String phoneNumber, BigDecimal salary, int hoursWorkedMonth, EmploymentType employmentType, ContractType contractType, BigDecimal bonusLstMonth) {
        super(firstName, lastName, emailAddresses, phoneNumber, salary, hoursWorkedMonth, employmentType, contractType);
        this.bonusLstMonth = bonusLstMonth;
    }

    public BigDecimal getBonusLstMonth() {
        return bonusLstMonth;
    }

    @Override
    public String toString() {
        return "ManagerEmployee{" +
                "bonusLstMonth=" + bonusLstMonth +
                '}';
    }
}

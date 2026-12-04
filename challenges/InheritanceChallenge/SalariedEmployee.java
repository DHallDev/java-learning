import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class SalariedEmployee extends Employee {
    private double annualSalary;
    private boolean isRetired;

    public SalariedEmployee(String name, String birthDate, String endDate, long employeeId, String hireDate, double annualSalary) {
        super(name, birthDate, endDate, employeeId, hireDate);
        this.annualSalary = annualSalary;
    }

    @Override
    public double collectPay() {
        return annualSalary / 12;
    }

    public boolean retire() {
        String terminationDate = terminate();
        DateTimeFormatter retireDateFormat = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        LocalDate retireDate = LocalDate.parse(terminationDate, retireDateFormat);
        isRetired = LocalDate.now().isAfter(retireDate);
        return isRetired;
    }

    @Override
    public String toString() {
        return "SalariedEmployee{" +
                "annualSalary=" + annualSalary +
                ", isRetired=" + isRetired +
                "} " + super.toString();
    }
}

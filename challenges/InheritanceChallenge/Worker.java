import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Worker {
    private String name;
    private String birthDate;
    private String endDate;

    public Worker(String name, String birthDate, String endDate) {
        this.name = name;
        this.birthDate = birthDate;
        this.endDate = endDate;
    }

    public int getAge() {
        LocalDate today = LocalDate.now();
        DateTimeFormatter birthDateFormat = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        LocalDate birthYearToDate = LocalDate.parse(birthDate, birthDateFormat);
        System.out.println(birthYearToDate);
        return today.getYear() - birthYearToDate.getYear();
    }

    public double collectPay() {
        return 0.0;
    }

    public String terminate() {
        return endDate;
    }

    @Override
    public String toString() {
        return "Worker{" +
                "name='" + name + '\'' +
                ", birthDate='" + birthDate + '\'' +
                ", endDate='" + endDate + '\'' +
                '}';
    }
}

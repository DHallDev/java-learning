public class Main {

    public static void main(String[] args) {
        SalariedEmployee jimmy = new SalariedEmployee("Jimmy", "12/07/1941", "12/11/2032", 213789646486437574L, "02/14/2026", 33000.0);
        System.out.println("Salaried Employee: " + jimmy.toString());
        System.out.println("is Jimmy retired: " + jimmy.retire());
        System.out.println("Jimmy's month salary is: " + jimmy.collectPay());

        System.out.println();

        HourlyEmployee jones = new HourlyEmployee("Jones", "11/10/2000", "12/11/2032", 678678687681235545L, "01/01/2026", 16.25);
        System.out.println("Hourly Employee: " + jones.toString());
        System.out.println("Jones monthly salary is $"  + jones.collectPay());
        System.out.println("If Jones get doubles pay would be $" + jones.getDoublePay());
    }
}

/*

 */

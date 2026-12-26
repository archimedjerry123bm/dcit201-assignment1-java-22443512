public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Kofi Mensah", "ST-01", 4500.0),
            new HourlyEmployee("Efia Owusu", "ST-02", 30.0, 175.0),
            new CommissionEmployee("Yaw Darko", "ST-03", 2000.0, 15000.0, 0.08),
            new Intern("Akua Serwaa", "ST-04")
        };

        for (Employee e : staff) {
            System.out.println(e);
            System.out.println("  " + Payroll.describe(e));
        }

        System.out.printf("Total Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default bonus (10%%) for %s: GHS %.2f%n",
            staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom bonus (15%%) for %s: GHS %.2f%n",
            staff[0].getName(), Payroll.calculateBonus(staff[0], 15.0));
    }
}



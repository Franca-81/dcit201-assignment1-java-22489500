public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akua Mensah", "STF001", 4500.0),
            new HourlyEmployee("Kojo Antwi", "STF002", 35.0, 180.0),
            new CommissionEmployee("Esi Boateng", "STF003", 2000.0, 15000.0, 0.08),
            new Intern("Kwesi Appiah", "INT001")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Bonus (default 10%% for %s): GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("Bonus (15%% for %s): GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0], 0.15));

        System.out.println("\nStaff Descriptions:");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}

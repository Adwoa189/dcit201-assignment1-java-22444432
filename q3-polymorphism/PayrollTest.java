// Name: Agyei Christabel Adwoa
// Student ID: 22444432
// Question: 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama", "S001", 3000),
            new HourlyEmployee("Kofi", "S002", 10, 170),
            new CommissionEmployee("Esi", "S003", 2000, 1000, 0.10),
            new Intern("Yaw", "S004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("Total payroll: GHS " + Payroll.totalPayroll(staff));
        System.out.println("Bonus (10%): GHS " + Payroll.calculateBonus(staff[0]));
        System.out.println("Bonus (15%): GHS " + Payroll.calculateBonus(staff[0], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
// Name: Bernice Dwamena Nkansah
// Student ID: 22482791
// Question 3: Polymorphism

public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {

                new Employee(
                        "Bernice Dwamena",
                        "EMP001",
                        4000.0
                ),

                new HourlyEmployee(
                        "Ama Mensah",
                        "EMP002",
                        25.0,
                        170
                ),

                new CommissionEmployee(
                        "Kwame Asante",
                        "EMP003",
                        2500.0,
                        10000.0,
                        0.08
                ),

                new Intern(
                        "Akosua Boateng",
                        "EMP004"
                )
        };

        System.out.println("EMPLOYEE PAYROLL");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf(
                "%nTotal Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff)
        );

        System.out.printf(
                "10%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0])
        );

        System.out.printf(
                "15%% Bonus: GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15)
        );

        System.out.println("\n EMPLOYEE DESCRIPTIONS ");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}

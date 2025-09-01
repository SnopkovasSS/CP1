import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private final static Random RANDOM = new Random();
    private final static String[] NAMES = {"Иван", "Петр", "Сидор", "Алексей", "Василий", "Ольга"};
    private final static String[] SURNAMES = {"Иванов", "Сидоров", "Кузнецов", "Федорова", "Васильев", "Николаева"};
    private final static String[] PATRONYMIC_NAMES = {"Иванович", "Петрович", "Сидорович", "Алексеевич", "Васильевич", "Николаевна"};

    private final static Employee[] EMPLOYEES = new Employee[10];

    private static void initEmployees() {
        for (int i = 0; i < EMPLOYEES.length; i++) {
            String fullName =
                    SURNAMES[RANDOM.nextInt(SURNAMES.length)] + " " +
                            NAMES[RANDOM.nextInt(NAMES.length)] + " " +
                            PATRONYMIC_NAMES[RANDOM.nextInt(PATRONYMIC_NAMES.length)];
            EMPLOYEES[i] = new Employee(fullName, RANDOM.nextInt(5) + 1, RANDOM.nextInt(50_000) + 50_000);
        }
    }

    public static void main(String[] arg) {
        initEmployees();
        print();
        System.out.println("Сумма ЗП сотрудников " + calculateSum0fSalaries());
        System.out.println("Сумма c минимальной ЗП " + finedEmployeeWithMinSalary());
        System.out.println("Сумма с максимальной ЗП " + finedEmployeeWithMaxSalary());
        System.out.println("Средняя ЗП " + calculateAverage0fSalaries());
        printFullNames();


    }

    private static void print() {
        for (Employee employee : EMPLOYEES) {
            System.out.println(employee);
        }
    }

    private static int calculateSum0fSalaries() {
        int sum = 0;
        for (Employee employee : EMPLOYEES) {
            sum += employee.getSalary();
        }
        return sum;
    }

    private static Employee finedEmployeeWithMinSalary() {
        Employee employeeWithMinSalary = null;
        for (Employee employee : EMPLOYEES) {
            if (employeeWithMinSalary == null || employee.getSalary() < employeeWithMinSalary.getSalary()) {
                employeeWithMinSalary = employee;
            }

        }
        return employeeWithMinSalary;
    }

    private static Employee finedEmployeeWithMaxSalary() {
        Employee employeeWithMaxSalary = null;
        for (Employee employee : EMPLOYEES) {
            if (employeeWithMaxSalary == null || employee.getSalary() > employeeWithMaxSalary.getSalary()) {
                employeeWithMaxSalary = employee;
            }

        }
        return employeeWithMaxSalary;
    }

    private static double calculateAverage0fSalaries() {
        return (double) calculateSum0fSalaries() / EMPLOYEES.length;
    }

    private static void printFullNames() {
        for (Employee employee : EMPLOYEES) {
            System.out.println(employee.getFullName());
        }

    }

}











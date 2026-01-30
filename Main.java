import java.util.HashSet;
import java.util.Objects;
import java.util.Scanner;

public class Main {

    static boolean ordering = true;

    public static void menu() {
        System.out.println("\n******** Employee Management System ********");
        System.out.println("1. Add Employee");
        System.out.println("2. View Employee");
        System.out.println("3. Update Employee");
        System.out.println("4. Delete Employee");
        System.out.println("5. View All Employees");
        System.out.println("6. Exit");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        while (ordering) {
            menu();
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    service.addEmp();
                    break;
                case 2:
                    service.viewEmp();
                    break;
                case 3:
                    service.updateEmployee();
                    break;
                case 4:
                    service.deleteEmp();
                    break;
                case 5:
                    service.viewAllEmps();
                    break;
                case 6:
                    System.out.println("Thank you!");
                    ordering = false;
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
        sc.close();
    }
}

/* -------- EmployeeService CLASS -------- */

class EmployeeService {

    HashSet<Employee> empset = new HashSet<>();
    Scanner sc = new Scanner(System.in);

    public EmployeeService() {
        empset.add(new Employee(101, "Shital", 24, "Developer", "IT", 25000));
        empset.add(new Employee(102, "Meena", 26, "Tester", "CO", 57000));
    }

    public void addEmp() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        System.out.print("Enter Designation: ");
        String des = sc.next();

        System.out.print("Enter Department: ");
        String dept = sc.next();

        System.out.print("Enter Salary: ");
        double sal = sc.nextDouble();

        empset.add(new Employee(id, name, age, des, dept, sal));
        System.out.println("Employee Added Successfully");
    }

    public void viewEmp() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        for (Employee e : empset) {
            if (e.getId() == id) {
                System.out.println(e);
                return;
            }
        }
        System.out.println("Employee not found");
    }

    public void updateEmployee() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        for (Employee e : empset) {
            if (e.getId() == id) {
                System.out.print("Enter New Name: ");
                e.setName(sc.next());

                System.out.print("Enter New Salary: ");
                e.setSalary(sc.nextDouble());

                System.out.println("Employee Updated");
                return;
            }
        }
        System.out.println("Employee not found");
    }

    public void deleteEmp() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        Employee del = null;
        for (Employee e : empset) {
            if (e.getId() == id) {
                del = e;
            }
        }

        if (del != null) {
            empset.remove(del);
            System.out.println("Employee Deleted");
        } else {
            System.out.println("Employee not found");
        }
    }

    public void viewAllEmps() {
        for (Employee e : empset) {
            System.out.println(e);
        }
    }
}

/* -------- Employee CLASS -------- */

class Employee {

    private int id;
    private String name;
    private int age;
    private String designation;
    private String department;
    private double salary;

    public Employee(int id, String name, int age, String designation, String department, double salary) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.designation = designation;
        this.department = department;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + age + " " + designation + " " + department + " " + salary;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Employee other = (Employee) obj;
        return id == other.id;
    }
}

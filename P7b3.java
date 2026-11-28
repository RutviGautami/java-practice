class Member {
    String name;
    int age;
    String phoneNumber;
    String address;
    double salary;

    void printSalary() {
        System.out.println("Salary: " + salary);
    }
}

class Employee extends Member {
    String specialization;

    void printDetails() {
        System.out.println("Employee: " + name + ", Age: " + age + ", Phone: " + phoneNumber
                + ", Address: " + address + ", Specialization: " + specialization);
        printSalary();
    }
}

class Manager extends Member {
    String department;

    void printDetails() {
        System.out.println("Manager: " + name + ", Age: " + age + ", Phone: " + phoneNumber
                + ", Address: " + address + ", Department: " + department);
        printSalary();
    }
}

public class P7b3 {
    public static void main(String[] args) {
        Employee emp = new Employee();
        emp.name = "Aarav Patel";
        emp.age = 25;
        emp.phoneNumber = "9876543210";
        emp.address = "Rajkot, Gujarat";
        emp.salary = 55000;
        emp.specialization = "Backend Java";

        Manager mgr = new Manager();
        mgr.name = "Payal Kanjiya";
        mgr.age = 34;
        mgr.phoneNumber = "9712729166";
        mgr.address = "Gondal, Gujarat";
        mgr.salary = 92000;
        mgr.department = "Computer Engineering";

        emp.printDetails();
        mgr.printDetails();
    }
}

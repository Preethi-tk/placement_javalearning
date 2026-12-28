package constructor;class Employee {

    String name;
    int id;
    double salary;

    // Parameterized Constructor
    Employee(String n, int i, double s) {
        name = n;
        id = i;
        salary = s;
    }

    void display() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {

        Employee e1 = new Employee("Preethi", 101, 25000);
        Employee e2 = new Employee("Priya", 102, 30000);

        e1.display();
        e2.display();
    }
}

	
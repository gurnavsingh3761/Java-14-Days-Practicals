package Day12;
class Employee {

    int id;
    String name;
    String department;
    double salary;

    
    Employee() {
        System.out.println("Employee 1: Default record created");
    }

   
    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    
    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

   
    void display1() {
        System.out.println("Employee 1: Default record created");
    }

    void display2() {
        System.out.printf("Employee 2: %s, Rs. %.2f\n", name, salary);
    }

    void display3() {
        System.out.printf("Employee 3: %d, %s, %s, Rs. %.2f\n",
                id, name, department, salary);
    }
}


public class EmployeeRecordWithConstructorOverloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Employee e1 = new Employee();
	        Employee e2 = new Employee("Amit", 45000);
	        Employee e3 = new Employee(101, "Neha", "IT", 60000);

	        System.out.println("\nEMPLOYEE RECORDS");

	        e1.display1();
	        e2.display2();
	        e3.display3();

	}

}
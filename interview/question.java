package interview;

import java.util.HashMap;
import java.util.Map;
import java.util.Collection;

class Employee {
    String name;
    String sal;
    String phone;
    String add;
    String deptName;

    Employee(String name, String sal, String phone, String add, String deptName) {
        this.name = name;
        this.sal = sal;
        this.phone = phone;
        this.add = add;
        this.deptName = deptName;
    }
}

public class question {
    public static void main(String[] args) {
        


        Employee emp1 = new Employee("ayush", "50000", "1234567890", "123 Main St", "HR");
        Employee emp2 = new Employee("sabbir", "60000", "0987654321", "456 Elm St", "IT");
        Employee emp3 = new Employee("mobasir", "70000", "1122334455", "789 Oak St", "Finance");

        Map<String, Employee> empMap = new HashMap<String, Employee>();
        empMap.put(emp1.deptName, emp1);
        empMap.put(emp2.deptName, emp2);
        empMap.put(emp3.deptName, emp3);

        for (Map.Entry<String, Employee> entry : empMap.entrySet()) {
            String key = entry.getKey();
            Employee emp = entry.getValue();
            System.out.println("Department: " + key);
            System.out.println("Name: " + emp.name);
            System.out.println("Salary: " + emp.sal);
            System.out.println("Phone: " + emp.phone);
            System.out.println("Address: " + emp.add);

        }
    }

}

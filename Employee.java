import java.util.Scanner;
class Employee {
    String empname;
    float empsalary;
    Employee(String name,float salary){
        empname = name;
        empsalary = salary;
    }
    void display(){
        System.out.println("Employee Name: "+empname);
        System.out.println("Employee Salary: "+empsalary);
    }
    public static void main(String[] args){
        Employee e1 = new Employee("Nandhitha devi",55123.23f);
        e1.display();
    }
}

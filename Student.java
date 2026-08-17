import java.util.Scanner;
class Student {
    int rollno;
    String name;
    String dept;
    Student(){
        rollno = 31;
        name = "Nandhitha devi";
        dept = "M.tech(CSE)";
    }
    void display(){
        System.out.println("Roll no.: "+rollno);
        System.out.println("Name: "+name);
        System.out.println("Department: "+dept);
    }
    public static void main(String[] args){
        Student s1 = new Student();
        s1.display();
    }
}

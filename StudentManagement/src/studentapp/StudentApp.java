package studentapp;
import java.util.*;
class Person{
    int age;
    String person;
    Person(String person,int age){
        this.person=person;
        this.age=age;
    }
    public void display(){
        System.out.println("Name: "+person+"\nAge: "+age);
    }
}
class Student extends Person{
    String studentId;
    double gpa;
    Student(String person,int age,String studentId,double gpa){
        super(person,age);
        this.gpa=gpa;
        this.studentId=studentId;
    }
    public String getstudentId(){
        return studentId;
    }
    public double getgpa(){
        return gpa;
    }
    @Override
    public void display(){ 
        super.display();
        System.out.println("ID: "+studentId+"\nAge: "+gpa);
    }
}
public class StudentApp{
    private static List<Student>list=new ArrayList<>();
    private static Scanner sc=new Scanner(System.in);
    public static void main(String args[]){
        int choice;
        do{
            System.out.println("Student Management System");
            System.out.println("1.Add Student Detail");
            System.out.println("2.View Student Details");
            System.out.println("3.Exiting from the Program");
            choice=sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1:
                    addStudent();
                    break;
                case 2:
                    DisplayStudents();
                    break;
                
                case 3:
                    System.out.println("Exiting from the program");
                    break;
                default:
                    System.out.println("Invalid Choice");
            }
        }while(choice!=3);
    }
   public static void addStudent(){
        System.out.println("Enter your Name");
        String person=sc.nextLine();
        
        System.out.println("Enter your Age: ");
        int age=sc.nextInt();
        sc.nextLine();
    
        System.out.println("Enter your ID");
        String ID=sc.nextLine();
        
        System.out.println("Enter your GPA: ");
        double gpa=sc.nextDouble();
        sc.nextLine();
        Student st=new Student(person,age,ID,gpa);
        list.add(st);
        System.out.println("Student Detail Added Successfully");
        System.out.println();
    }
    public static void DisplayStudents(){
        if(list.isEmpty()){
        System.out.println("No Student Record Found.");
        }
        else{
            for(Student s:list){
                System.out.println("-------------");
                s.display();
            }
        }
    }
}
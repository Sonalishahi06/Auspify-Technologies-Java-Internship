import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

     ArrayList<Student> students=new ArrayList<>();
     Scanner sc=new Scanner(System.in);
     while(true){
         System.out.println("\n===== Student Management System =====");
         System.out.println("1. Add Student");
         System.out.println("2. View Students");
         System.out.println("3. Search Student");
         System.out.println("4. Exit");

         System.out.print("Enter your choice: ");
         int choice = sc.nextInt();

         switch (choice){
             case 1:
                 System.out.print("Enter Student ID: ");
                 int id = sc.nextInt();
                 sc.nextLine();
                 System.out.println("Enter Student Name: ");
                 String name=sc.nextLine();
                 System.out.print("Enter Student Marks: ");
                 double marks = sc.nextDouble();
                 Student student = new Student(id, name, marks);
                 students.add(student);

                 System.out.println("Student added successfully!");
                 break;

             case 2:
                 if(students.isEmpty()){
                     System.out.println("No student records found.");
                 } else{
                     for (Student s : students) {
                         s.display();
                     }
                 }
                 break;

             case 3:

                 System.out.print("Enter Student ID to search: ");
                 int searchId = sc.nextInt();

                 boolean found = false;

                 for (Student s : students) {

                     if (s.getId() == searchId) {
                         s.display();
                         found = true;
                         break;
                     }
                 }

                 if (!found) {
                     System.out.println("Student not found!");
                 }
                 break;
             case 4:
                 System.out.println("Thank you!");
                 sc.close();
                 return;

             default:
                 System.out.println("Invalid choice!");
         }
     }

        }
    }

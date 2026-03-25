package Studentmanagementsystem;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        Scanner sc = new Scanner(System.in);
        int choice;
        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            try{
            choice = sc.nextInt();
            sc.nextLine(); 
            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Address: ");
                    String address = sc.nextLine();
                    manager.addStudent(name, marks, address);
                    break;
                case 2:
                    manager.viewAll();
                    break;
                case 3:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    manager.searchById(id);
                    break;
                case 4:
                    System.out.print("Enter ID: ");
                    int roll = sc.nextInt();
                    System.out.print("Enter New Marks: ");
                    int newMarks = sc.nextInt();
                    manager.updateMarks(roll, newMarks);
                    break;
                case 5:
                    System.out.print("Enter ID to Delete: ");
                    int delId = sc.nextInt();
                    manager.deleteStudent(delId);
                    break;
                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
            }
            catch(ArithmeticException e){
                System.out.println(e.getMessage());
            }
            catch(Exception e){
                System.out.println(e.getMessage());
            }
            finally{
                System.out.println("operations completed");
            }
        }
    }
}
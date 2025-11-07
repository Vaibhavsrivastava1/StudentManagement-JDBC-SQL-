import java.sql.Connection;
import java.util.Scanner;

public class StudentManagement {

    public static void main(String[] args) {

        try (Connection con = DBconnection.getConnection()) {
        if (con != null) {
            System.out.println("✅ Connection successful!");
        } else {
            System.out.println("❌ Connection failed!");
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
        
    

    StudentDA0 dao = new StudentDA0();
    Scanner sc = new Scanner(System.in);
    
    while(true){
          System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int x = sc.nextInt();
            sc.nextLine();

            switch (x) {
                case 1 ->{
                     System.out.print("Roll No: ");
                    int rollNo = sc.nextInt(); sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Course: ");
                    String course = sc.nextLine();
                    System.out.print("Marks: ");
                    double marks = sc.nextDouble();
                    dao.addStudent(new Student(rollNo,name, course , marks ));

                }

                case 2 ->{

                    System.out.println();
                    try {
                        System.out.println("Loading Data");
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        // TODO Auto-generated catch block
                        e.printStackTrace();
                    }

                     dao.getStudents();}
                case 3 -> {
                    
                     System.out.print("Roll No: ");
                    int rollNo = sc.nextInt(); sc.nextLine();
                    dao.getStudentByRollNo(rollNo);
                    

                    

                }
                case 4 ->{
                     System.out.print("Enter Roll No: ");
                    int rollNo = sc.nextInt(); sc.nextLine();
                      System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("New Course: ");
                    String course = sc.nextLine();
                    System.out.print("New Marks: ");
                    double marks = sc.nextDouble();
                    dao.updateStudent(new Student(rollNo , name , course , marks));

                }
                 case 5 -> {
                    System.out.print("Enter Roll No: ");
                    int rollNo = sc.nextInt();
                    dao.deleteStudent(rollNo);
                }
                case 6 -> {
                    System.out.println("Exiting... Bye!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }

    }
}
}

    


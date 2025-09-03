import java.sql.*;
import java.util.Scanner;

    public class StudentRecord {
        public static void main(String[] args) {
            connect();
            int choice;
            do {
                System.out.println("\n=== Student Management System ===");
                System.out.println("1. Add Student");
                System.out.println("2. View All Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Search Student");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");
                choice = StudentRecord.sc.nextInt();

                switch (choice) {
                    case 1: addStudent(); break;
                    case 2: viewStudents(); break;
                    case 3: updateStudent(); break;
                    case 4: deleteStudent(); break;
                    case 5: searchStudent(); break;
                    case 6: System.out.println("Exiting..."); break;
                    default: System.out.println("Invalid Choice!");
                }
            } while (choice != 6);

            try {
                StudentRecord.conn.close();
            } catch (Exception e) {
                System.out.println(" Error Closing Connection: " + e.getMessage());
            }

        }
    public static final String URL = "jdbc:mysql://localhost:3306/ student_data";
    static final String USER = "root";   // change if needed
    static final String PASSWORD = "1998";

    static Connection conn;
    static Scanner sc = new Scanner(System.in);

    public static void connect() {
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connected to Database!");
        } catch (Exception e) {
            System.out.println("Connection Failed: " + e.getMessage());
            System.exit(0);
        }
    }

    public static void addStudent() {
        try {
            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Course: ");
            String course = sc.nextLine();
            System.out.print("Enter Email: ");
            String email = sc.nextLine();
            System.out.print("Enter Contact: ");
            String contact = sc.nextLine();

            PreparedStatement pst = conn.prepareStatement("INSERT INTO student VALUES(?,?,?,?,?,?)");
            pst.setInt(1, id);
            pst.setString(2, name);
            pst.setInt(3, age);
            pst.setString(4, course);
            pst.setString(5, email);
            pst.setString(6, contact);

            pst.executeUpdate();
            System.out.println("Student Added Successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    public static void viewStudents() {
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM student");

            System.out.println("\n--- Student Records ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt(1));
                System.out.println("Name: " + rs.getString(2));
                System.out.println("Age: " + rs.getInt(3));
                System.out.println("Course: " + rs.getString(4));
                System.out.println("Email: " + rs.getString(5));
                System.out.println("Contact: " + rs.getString(6));
                System.out.println("------------------------");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 3. Update Student
    public static void updateStudent() {
        try {
            System.out.print("Enter Student ID to Update: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter New Course: ");
            String course = sc.nextLine();
            System.out.print("Enter New Contact: ");
            String contact = sc.nextLine();

            PreparedStatement pst = conn.prepareStatement("UPDATE student SET course=?, contact=? WHERE id=?");
            pst.setString(1, course);
            pst.setString(2, contact);
            pst.setInt(3, id);

            int rows = pst.executeUpdate();
            if (rows > 0) {
                System.out.println("Student Updated Successfully!");
            } else {
                System.out.println("Student Not Found!");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    public static void deleteStudent() {
        try {
            System.out.print("Enter Student ID to Delete: ");
            int id = sc.nextInt();

            PreparedStatement pst = conn.prepareStatement("DELETE FROM student   WHERE id=?");
            pst.setInt(1, id);

            int rows = pst.executeUpdate();
            if (rows > 0) {
                System.out.println("Student Deleted Successfully!");
            } else {
                System.out.println("Student Not Found!");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    public static void searchStudent() {
        try {
            System.out.print("Enter Student ID to Search: ");
            int id = sc.nextInt();

            PreparedStatement pst = conn.prepareStatement("SELECT * FROM student WHERE id=?");
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                System.out.println("\n--- Student Found ---");
                System.out.println("ID: " + rs.getInt(1));
                System.out.println("Name: " + rs.getString(2));
                System.out.println("Age: " + rs.getInt(3));
                System.out.println("Course: " + rs.getString(4));
                System.out.println("Email: " + rs.getString(5));
                System.out.println("Contact: " + rs.getString(6));
            } else {
                System.out.println("Student Not Found!");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

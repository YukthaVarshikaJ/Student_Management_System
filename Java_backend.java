import java.sql.*;
import java.util.Scanner;

public class StudentManagement {

    static final String DB_URL = "jdbc:mysql://localhost:3306/studentdb";
    static final String USER = "root";
    static final String PASS = "password";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);

            while (true) {
                System.out.println("\n===== Student Management System =====");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Delete Student");
                System.out.println("4. Exit");
                System.out.print("Enter Choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Course: ");
                        String course = sc.nextLine();

                        String insertQuery = "INSERT INTO students(name, age, course) VALUES (?, ?, ?)";
                        PreparedStatement pst = conn.prepareStatement(insertQuery);
                        pst.setString(1, name);
                        pst.setInt(2, age);
                        pst.setString(3, course);

                        int rows = pst.executeUpdate();
                        if (rows > 0) {
                            System.out.println("Student Added Successfully!");
                        }
                        break;

                    case 2:
                        String selectQuery = "SELECT * FROM students";
                        Statement stmt = conn.createStatement();
                        ResultSet rs = stmt.executeQuery(selectQuery);

                        System.out.println("\nID\tName\tAge\tCourse");
                        while (rs.next()) {
                            System.out.println(
                                rs.getInt("id") + "\t" +
                                rs.getString("name") + "\t" +
                                rs.getInt("age") + "\t" +
                                rs.getString("course")
                            );
                        }
                        break;

                    case 3:
                        System.out.print("Enter Student ID to Delete: ");
                        int id = sc.nextInt();

                        String deleteQuery = "DELETE FROM students WHERE id=?";
                        PreparedStatement pstDelete = conn.prepareStatement(deleteQuery);
                        pstDelete.setInt(1, id);

                        int deleted = pstDelete.executeUpdate();
                        if (deleted > 0) {
                            System.out.println("Student Deleted Successfully!");
                        } else {
                            System.out.println("Student Not Found!");
                        }
                        break;

                    case 4:
                        System.out.println("Exiting...");
                        conn.close();
                        sc.close();
                        System.exit(0);

                    default:
                        System.out.println("Invalid Choice!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

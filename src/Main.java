import java.sql.*;
import java.util.Scanner;

public class Main {
    static Connection getConnection() throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://localhost:3306/student_db", "root", "root");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        outer:
        while (true) {
            System.out.println("========= STUDENT MANAGEMENT SYSTEM =========");
            System.out.println("1. Add New Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student Details");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.println("============================================");
            System.out.println("Enter your choice:");
            String choice = sc.nextLine();
            switch (choice) {
                case "1":
                    try (Connection con = getConnection()) {
                        PreparedStatement ps = con.prepareStatement("INSERT INTO students(name,phone,course,age)VALUES (?,?,?,?);");
                        System.out.println("Enter name :");
                        String name = sc.nextLine();
                        ps.setString(1, name);
                        System.out.println("Enter contact no. :");
                        String num = sc.nextLine();
                        ps.setString(2, num);
                        System.out.println("Enter course :");
                        String course = sc.nextLine();
                        ps.setString(3, course);
                        System.out.println("Enter age :");
                        int age = sc.nextInt();
                        ps.setInt(4, age);
                        sc.nextLine();

                        int rowsUpdated = ps.executeUpdate();
                        if (rowsUpdated >= 1) {
                            System.out.println("Insertion successful ! " + rowsUpdated + "row(s) updated");
                        } else {
                            System.out.println("Insertion failed");
                        }

                    } catch (SQLException e) {
                        e.printStackTrace();
                    }

                    break;
                case "2":
                    try (Connection con = getConnection()) {
                        Statement st = con.createStatement();
                        ResultSet rs = st.executeQuery("SELECT * FROM students");
                        System.out.printf("%-5s %-20s %-15s %-10s %-5s%n", "ID", "NAME", "PHONE", "COURSE", "AGE");
                        while (rs.next()) {
                            System.out.printf("%-5d %-20s %-15s %-10s %-5d%n", rs.getInt("student_id"), rs.getString("name"), rs.getString("phone"), rs.getString("course"), rs.getInt("age"));
                        }
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    break;
                case "3":
                    //searching student by id :
                    try (Connection con = getConnection()) {
                        PreparedStatement ps = con.prepareStatement("SELECT * FROM students WHERE student_id = ?");
                        System.out.println("Enter student ID : ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        ps.setInt(1, id);
                        ResultSet rs = ps.executeQuery();
                        while (rs.next()) {
                            System.out.println("Name : " + rs.getString("name"));
                            System.out.println("Phone : " + rs.getString("phone"));
                            System.out.println("Course : " + rs.getString("course"));
                            System.out.println("age : " + rs.getInt("age"));
                        }

                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    break;
                case "4":
                    //Update Student Details
                    try (Connection con = getConnection()) {
                        System.out.println("Enter student id : ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Enter column to update (\n1. Name\n2. Phone\n3. Course\n4. Age): ");
                        int column = sc.nextInt();
                        sc.nextLine();
                        if (column == 1) {
                            System.out.println("Enter the new name :");
                            String name = sc.nextLine();
                            PreparedStatement ps = con.prepareStatement("UPDATE students SET name =? WHERE student_id = ?");
                            ps.setInt(2, id);
                            ps.setString(1, name);
                            int result = ps.executeUpdate();
                            if (result > 0) {
                                System.out.println("Updation Successful !");
                            }
                        } else if (column == 2) {
                            System.out.println("Enter new number : ");
                            String number = sc.nextLine();
                            PreparedStatement ps = con.prepareStatement("UPDATE students SET phone =? WHERE student_id = ?");
                            ps.setInt(2, id);
                            ps.setString(1, number);
                            int result = ps.executeUpdate();
                            if (result > 0) {
                                System.out.println("Updation Successful !");
                            }
                        } else if (column == 3) {
                            System.out.println("Enter new course : ");
                            String course = sc.nextLine();
                            PreparedStatement ps = con.prepareStatement("UPDATE students SET course =? WHERE student_id = ?");
                            ps.setInt(2, id);
                            ps.setString(1, course);
                            int result = ps.executeUpdate();
                            if (result > 0) {
                                System.out.println("Updation Successful !");
                            }
                        } else if (column == 4) {
                            System.out.println("Enter new age : ");
                            int age = sc.nextInt();
                            sc.nextLine();
                            PreparedStatement ps = con.prepareStatement("UPDATE students SET age =? WHERE student_id = ?");
                            ps.setInt(2, id);
                            ps.setInt(1, age);
                            int result = ps.executeUpdate();
                            if (result > 0) {
                                System.out.println("Updation Successful !");
                            }
                        } else {
                            System.out.println("Enter Valid choice !");
                        }


                    } catch (SQLException e) {
                        e.printStackTrace();
                    }

                    break;
                case "5":
                    //Delete Student
                    try (Connection con = getConnection()) {
                        System.out.println("Enter student id : ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        PreparedStatement ps = con.prepareStatement("DELETE FROM students WHERE student_id = ?;");
                        ps.setInt(1, id);
                        int result = ps.executeUpdate();
                        if (result > 0) System.out.println("Deletion successful!");
                        else System.out.println("Student not found!");
                    } catch (SQLException e) {
                        e.printStackTrace();
                    }
                    break;
                case "6":
                    // Exit
                    break outer;
                default:
                    System.out.println("Enter valid choice");
            }
        }
    }
}
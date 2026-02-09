import java.sql.*;
import java.util.Scanner;

public class student {

    // SHOW ALL
    public void showAll(Connection conn) {

        String sql = "SELECT * FROM STUDENTS";

        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\nID | NAME | ROLL | CONTACT | EMAIL | DEPT");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("ID") + " | " +
                                rs.getString("NAME") + " | " +
                                rs.getString("ROLL_NO") + " | " +
                                rs.getLong("CONTACT") + " | " +
                                rs.getString("EMAIL") + " | " +
                                rs.getString("DEPARTMENT")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ADD
    public void add(Connection conn, Scanner sc) {

        String sql =
                "INSERT INTO STUDENTS(ID,NAME,ROLL_NO,PHONE,EMAIL,DEPARTMENT) " +
                        "VALUES (?,?,?,?,?,?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            System.out.print("Enter ID: ");
            ps.setInt(1, sc.nextInt());
            sc.nextLine();

            System.out.print("Enter Name: ");
            ps.setString(2, sc.nextLine());

            System.out.print("Enter Roll No: ");
            ps.setString(3, sc.nextLine());

            System.out.print("Enter Contact: ");
            ps.setLong(4, sc.nextLong());
            sc.nextLine();

            System.out.print("Enter Email: ");
            ps.setString(5, sc.nextLine());

            System.out.print("Enter Department: ");
            ps.setString(6, sc.nextLine());

            ps.executeUpdate();
            System.out.println("Student added ✔️");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // UPDATE PHONE
    public void update(Connection conn, Scanner sc) {

        String sql = "UPDATE STUDENTS SET PHONE=? WHERE ID=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            System.out.print("Enter ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Contact: ");
            long phone = sc.nextLong();

            ps.setLong(1, phone);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Updated ✔️");
            else
                System.out.println("Student not found!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void delete(Connection conn, Scanner sc) {

        String sql = "DELETE FROM STUDENTS WHERE ID=?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            System.out.print("Enter ID to delete: ");
            int id = sc.nextInt();

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Deleted ✔️");
            else
                System.out.println("Student not found!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
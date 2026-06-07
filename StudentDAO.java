package db;

import model.Student;
import java.sql.*;

/**
 * StudentDAO.java
 * Course : SE-409 — Advanced Enterprise Java
 * Student: Fahim Reza | ID: 1032
 *
 * Handles all JDBC database operations:
 *  - insertStudent()     → INSERT into DB
 *  - displayAllRecords() → SELECT and print all rows
 */
public class StudentDAO {

    // ── Insert one student into DB ────────────────────────────────────
    public static void insertStudent(Student s) {
        String sql = "INSERT INTO student_results (student_id, student_name, mark1, mark2, mark3, total, grade) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1,    s.getId());
            ps.setString(2, s.getName());
            ps.setInt(3,    s.getMarks()[0]);
            ps.setInt(4,    s.getMarks()[1]);
            ps.setInt(5,    s.getMarks()[2]);
            ps.setInt(6,    s.getTotal());
            ps.setString(7, s.getGrade());

            ps.executeUpdate();
            System.out.println("  [DB] Inserted → " + s.getName() + " (ID: " + s.getId() + ")");

        } catch (SQLException e) {
            System.err.println("  [DB Error - insert]: " + e.getMessage());
        }
    }

    // ── Fetch and display all records from DB ─────────────────────────
    public static void displayAllRecords() {
        String sql = "SELECT * FROM student_results ORDER BY student_id";

        System.out.println("\n╔══════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                  DATABASE — student_results TABLE                       ║");
        System.out.println("╠══════╦═════════════════╦═══════╦═══════╦═══════╦═══════╦═══════╦═══════╣");
        System.out.printf( "║ %-4s ║ %-15s ║ %-5s ║ %-5s ║ %-5s ║ %-5s ║ %-5s ║ %-5s ║%n",
                "ID", "Name", "M1", "M2", "M3", "Total", "Grade", "");
        System.out.println("╠══════╬═════════════════╬═══════╬═══════╬═══════╬═══════╬═══════╬═══════╣");

        try (Connection conn = DBConnection.getConnection();
             Statement  st   = conn.createStatement();
             ResultSet  rs   = st.executeQuery(sql)) {

            int count = 0;
            while (rs.next()) {
                count++;
                System.out.printf("║ %-4d ║ %-15s ║ %-5d ║ %-5d ║ %-5d ║ %-5d ║ %-5s ║       ║%n",
                        rs.getInt("student_id"),
                        rs.getString("student_name"),
                        rs.getInt("mark1"),
                        rs.getInt("mark2"),
                        rs.getInt("mark3"),
                        rs.getInt("total"),
                        rs.getString("grade"));
            }

            System.out.println("╚══════╩═════════════════╩═══════╩═══════╩═══════╩═══════╩═══════╩═══════╝");
            System.out.println("  Total records in database: " + count);

        } catch (SQLException e) {
            System.err.println("  [DB Error - display]: " + e.getMessage());
        }
    }
}

import model.Student;
import db.StudentDAO;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

/**
 * StudentResultSystem.java
 * Course : SE-409 — Advanced Enterprise Java
 * Student: Fahim Reza | ID: 1032
 *
 * Collections used:
 *   - String[]                    → store student names
 *   - HashMap<Integer, Integer[]> → store student ID and marks
 */
public class StudentResultSystem {

    // ── Required Collections ──────────────────────────────────────────
    static String[]                    studentNames;              // Array for names
    static HashMap<Integer, Integer[]> studentMarksMap = new HashMap<>(); // ID → Marks

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║       Student Result System              ║");
        System.out.println("║       SE-409 | Fahim Reza | ID: 1032    ║");
        System.out.println("╚══════════════════════════════════════════╝");

        System.out.print("\nHow many students? ");
        int n = sc.nextInt();
        sc.nextLine();

        studentNames = new String[n];   // initialize array

        // ── Input Loop ────────────────────────────────────────────────
        for (int i = 0; i < n; i++) {
            System.out.println("\n─── Student " + (i + 1) + " ───────────────────────");

            System.out.print("Student ID   : ");
            int id = sc.nextInt(); sc.nextLine();

            System.out.print("Student Name : ");
            String name = sc.nextLine();

            Integer[] marks = new Integer[3];
            System.out.println("Enter marks for 3 subjects:");
            for (int j = 0; j < 3; j++) {
                System.out.print("  Subject " + (j + 1) + " : ");
                marks[j] = sc.nextInt();
            }
            sc.nextLine();

            // Store in collections
            studentNames[i] = name;
            studentMarksMap.put(id, marks);
        }

        // ── Display Collections ───────────────────────────────────────
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║         IN-MEMORY COLLECTIONS            ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println("studentNames[]    : " + Arrays.toString(studentNames));
        System.out.println("studentMarksMap   : " + studentMarksMap.toString()
                .replace("=", " → "));

        // ── Calculate & Insert into DB ────────────────────────────────
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║         RESULT CALCULATION & DB INSERT   ║");
        System.out.println("╚══════════════════════════════════════════╝");

        int nameIdx = 0;
        for (HashMap.Entry<Integer, Integer[]> entry : studentMarksMap.entrySet()) {
            int      id     = entry.getKey();
            Integer[] iMarks = entry.getValue();
            int[]    marks  = Arrays.stream(iMarks).mapToInt(Integer::intValue).toArray();
            String   name   = studentNames[nameIdx++];

            Student s = new Student(id, name, marks);

            System.out.println("\n  " + s);
            StudentDAO.insertStudent(s);
        }

        // ── Display All from Database ─────────────────────────────────
        StudentDAO.displayAllRecords();

        System.out.println("\n✔ All done! Data saved to database successfully.");
        sc.close();
    }
}

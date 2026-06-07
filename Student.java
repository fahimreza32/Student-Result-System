package model;

/**
 * Student.java
 * Course : SE-409 — Advanced Enterprise Java
 * Student: Fahim Reza | ID: 1032
 */
public class Student {

    private int    id;
    private String name;
    private int[]  marks;   // 3 subjects
    private int    total;
    private String grade;

    public Student(int id, String name, int[] marks) {
        this.id    = id;
        this.name  = name;
        this.marks = marks;
        this.total = calculateTotal();
        this.grade = calculateGrade();
    }

    // ── Calculate total marks ─────────────────────────────
    private int calculateTotal() {
        int sum = 0;
        for (int m : marks) sum += m;
        return sum;
    }

    // ── Assign grade based on average ────────────────────
    private String calculateGrade() {
        double avg = (double) total / marks.length;
        if (avg >= 90) return "A+";
        else if (avg >= 80) return "A";
        else if (avg >= 70) return "B";
        else if (avg >= 60) return "C";
        else if (avg >= 50) return "D";
        else                return "F";
    }

    // ── Getters ──────────────────────────────────────────
    public int    getId()    { return id; }
    public String getName()  { return name; }
    public int[]  getMarks() { return marks; }
    public int    getTotal() { return total; }
    public String getGrade() { return grade; }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %-15s | Marks: [%d, %d, %d] | Total: %d | Grade: %s",
                id, name, marks[0], marks[1], marks[2], total, grade);
    }
}

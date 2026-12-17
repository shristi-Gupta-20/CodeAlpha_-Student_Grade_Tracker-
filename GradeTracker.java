import java.util.ArrayList;

/** Saare students ko manage karta hai aur reports banata hai. */
public class GradeTracker {
    private final ArrayList<Student> students = new ArrayList<>();
    private int nextId = 1;

    public ArrayList<Student> getStudents() {
        return students;
    }

    public boolean isEmpty() {
        return students.isEmpty();
    }

    public Student addStudent(String name) {
        Student s = new Student(nextId++, name);
        students.add(s);
        return s;
    }

    public Student findById(int id) {
        for (Student s : students)
            if (s.getId() == id)
                return s;
        return null;
    }

    public boolean removeStudent(int id) {
        Student s = findById(id);
        return s != null && students.remove(s);
    }

    // ---------- Class-level statistics ----------

    /** Un students ki list jinke grades hain. */
    private ArrayList<Student> graded() {
        ArrayList<Student> list = new ArrayList<>();
        for (Student s : students)
            if (s.hasGrades())
                list.add(s);
        return list;
    }

    public double classAverage() {
        double sum = 0;
        int count = 0;
        for (Student s : students) {
            for (double g : s.getGrades()) {
                sum += g;
                count++;
            }
        }
        return count == 0 ? 0 : sum / count;
    }

    /** Sabse zyada score wala student (ek score ke hisaab se). */
    public Student studentWithHighestScore() {
        Student best = null;
        for (Student s : graded()) {
            if (best == null || s.getHighest() > best.getHighest())
                best = s;
        }
        return best;
    }

    public Student studentWithLowestScore() {
        Student worst = null;
        for (Student s : graded()) {
            if (worst == null || s.getLowest() < worst.getLowest())
                worst = s;
        }
        return worst;
    }

    /** Best average wala student (topper). */
    public Student topper() {
        Student best = null;
        for (Student s : graded()) {
            if (best == null || s.getAverage() > best.getAverage())
                best = s;
        }
        return best;
    }

    // ---------- Reports ----------

    public void printStudentDetails(Student s) {
        System.out.println("\n--- Student Details ---");
        System.out.println("ID      : " + s.getId());
        System.out.println("Name    : " + s.getName());
        if (!s.hasGrades()) {
            System.out.println("Grades  : (koi grade add nahi hua)");
            return;
        }
        System.out.print("Grades  : ");
        for (int i = 0; i < s.getGrades().size(); i++) {
            System.out.print((i + 1) + ")" + fmt(s.getGrades().get(i)) + "  ");
        }
        System.out.println();
        System.out.println("Average : " + String.format("%.2f", s.getAverage()));
        System.out.println("Highest : " + fmt(s.getHighest()));
        System.out.println("Lowest  : " + fmt(s.getLowest()));
        System.out.println("Grade   : " + s.getLetterGrade());
    }

    public void printSummaryReport() {
        System.out.println("\n================ STUDENT SUMMARY REPORT ================");
        if (students.isEmpty()) {
            System.out.println("Abhi koi student nahi hai.");
            return;
        }
        System.out.printf("%-4s %-18s %-7s %-9s %-8s %-8s %-6s%n",
                "ID", "Name", "Grades", "Average", "Highest", "Lowest", "Grade");
        System.out.println("--------------------------------------------------------------");
        for (Student s : students) {
            if (s.hasGrades()) {
                System.out.printf("%-4d %-18s %-7d %-9.2f %-8s %-8s %-6s%n",
                        s.getId(), cut(s.getName(), 18), s.getGrades().size(), s.getAverage(),
                        fmt(s.getHighest()), fmt(s.getLowest()), s.getLetterGrade());
            } else {
                System.out.printf("%-4d %-18s %-7d %-9s %-8s %-8s %-6s%n",
                        s.getId(), cut(s.getName(), 18), 0, "-", "-", "-", "-");
            }
        }
        System.out.println("--------------------------------------------------------------");
        printClassStats();
    }

    public void printClassStats() {
        System.out.println("\n--- Class Statistics ---");
        System.out.println("Total students : " + students.size());
        if (graded().isEmpty()) {
            System.out.println("Abhi kisi student ke grades nahi hain.");
            return;
        }
        Student hi = studentWithHighestScore();
        Student lo = studentWithLowestScore();
        Student top = topper();
        System.out.println("Class average  : " + String.format("%.2f", classAverage()));
        System.out.println("Highest score  : " + fmt(hi.getHighest()) + "  (" + hi.getName() + ")");
        System.out.println("Lowest score   : " + fmt(lo.getLowest()) + "  (" + lo.getName() + ")");
        System.out.println("Topper (avg)   : " + top.getName() + "  (" + String.format("%.2f", top.getAverage()) + ")");
    }

    // ---------- helpers ----------

    /** 85.0 -> "85", 85.5 -> "85.5" */
    static String fmt(double d) {
        return d == Math.floor(d) ? String.valueOf((long) d) : String.valueOf(d);
    }

    private static String cut(String s, int max) {
        return s.length() <= max ? s : s.substring(0, max - 1) + ".";
    }
}

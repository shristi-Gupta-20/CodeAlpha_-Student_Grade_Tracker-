import java.util.Scanner;

/**
 * Student Grade Tracker (console based).
 * Compile: javac *.java
 * Run: java Main
 */
public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final GradeTracker tracker = new GradeTracker();

    public static void main(String[] args) {
        System.out.println("=====================================");
        System.out.println("      STUDENT GRADE TRACKER");
        System.out.println("=====================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choice: ", 0, 9);
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    addGrades();
                    break;
                case 3:
                    viewStudent();
                    break;
                case 4:
                    editStudent();
                    break;
                case 5:
                    removeStudent();
                    break;
                case 6:
                    tracker.printSummaryReport();
                    break;
                case 7:
                    tracker.printClassStats();
                    break;
                case 8:
                    loadSample();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    break;
            }
        }
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println("\n---------------- MENU ----------------");
        System.out.println("1. Add student");
        System.out.println("2. Add grades to a student");
        System.out.println("3. View one student");
        System.out.println("4. Edit student (rename / delete a grade)");
        System.out.println("5. Remove student");
        System.out.println("6. Summary report (all students)");
        System.out.println("7. Class statistics (avg / highest / lowest)");
        System.out.println("8. Load sample data");
        System.out.println("0. Exit");
    }

    // ---------- menu actions ----------

    private static void addStudent() {
        String name = readName("Student name: ");
        Student s = tracker.addStudent(name);
        System.out.println("Added: " + s.getName() + " (ID " + s.getId() + ")");
        if (readYesNo("Abhi grades add karne hain? (y/n): "))
            addGradesTo(s);
    }

    private static void addGrades() {
        Student s = pickStudent();
        if (s != null)
            addGradesTo(s);
    }

    private static void addGradesTo(Student s) {
        System.out.println("Grades (0-100) space se alag karke likho, jaise: 85 90.5 78");
        System.out.print("Grades: ");
        String line = sc.nextLine().trim();
        if (line.isEmpty()) {
            System.out.println("Kuch enter nahi hua.");
            return;
        }

        int added = 0;
        for (String token : line.split("\\s+")) {
            try {
                double g = Double.parseDouble(token);
                if (g < 0 || g > 100) {
                    System.out.println("  Skip '" + token + "' (0-100 ke beech hona chahiye)");
                } else {
                    s.addGrade(g);
                    added++;
                }
            } catch (NumberFormatException e) {
                System.out.println("  Skip '" + token + "' (number nahi hai)");
            }
        }
        System.out.println(added + " grade(s) add hue. Ab average: "
                + (s.hasGrades() ? String.format("%.2f", s.getAverage()) : "-"));
    }

    private static void viewStudent() {
        Student s = pickStudent();
        if (s != null)
            tracker.printStudentDetails(s);
    }

    private static void editStudent() {
        Student s = pickStudent();
        if (s == null)
            return;
        System.out.println("1. Naam badlo");
        System.out.println("2. Ek grade delete karo");
        int c = readInt("Choice: ", 1, 2);
        if (c == 1) {
            s.setName(readName("Naya naam: "));
            System.out.println("Naam update ho gaya.");
        } else {
            if (!s.hasGrades()) {
                System.out.println("Is student ke grades nahi hain.");
                return;
            }
            tracker.printStudentDetails(s);
            int pos = readInt("Kaunsa grade number delete karna hai? ", 1, s.getGrades().size());
            s.removeGrade(pos);
            System.out.println("Grade delete ho gaya.");
        }
    }

    private static void removeStudent() {
        Student s = pickStudent();
        if (s == null)
            return;
        if (readYesNo("Sach me '" + s.getName() + "' ko remove karna hai? (y/n): ")) {
            tracker.removeStudent(s.getId());
            System.out.println("Student remove ho gaya.");
        }
    }

    private static void loadSample() {
        String[] names = { "Aarav Sharma", "Priya Verma", "Rohan Gupta", "Sneha Patel", "Kabir Singh" };
        double[][] marks = {
                { 88, 92, 79, 85 }, { 95, 91, 98, 94 }, { 62, 55, 70, 48 },
                { 76, 81, 69, 90 }, { 40, 52, 45, 58 }
        };
        for (int i = 0; i < names.length; i++) {
            Student s = tracker.addStudent(names[i]);
            for (double m : marks[i])
                s.addGrade(m);
        }
        System.out.println("5 sample students add ho gaye. Option 6 se report dekho.");
    }

    // ---------- input helpers ----------

    /** Student ID puchke student return karta hai (null agar nahi mila). */
    private static Student pickStudent() {
        if (tracker.isEmpty()) {
            System.out.println("Pehle koi student add karo.");
            return null;
        }
        System.out.println("\nStudents:");
        for (Student s : tracker.getStudents()) {
            System.out.println("  " + s.getId() + ". " + s.getName());
        }
        int id = readInt("Student ID: ", 1, Integer.MAX_VALUE);
        Student s = tracker.findById(id);
        if (s == null)
            System.out.println("ID " + id + " wala student nahi mila.");
        return s;
    }

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = sc.hasNextLine() ? sc.nextLine().trim() : "0";
            try {
                int v = Integer.parseInt(line);
                if (v >= min && v <= max)
                    return v;
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Galat input. " + (max == Integer.MAX_VALUE
                    ? "Number >= " + min + " do."
                    : "Number " + min + " se " + max + " ke beech do."));
        }
    }

    private static String readName(String prompt) {
        while (true) {
            System.out.print(prompt);
            String name = sc.hasNextLine() ? sc.nextLine().trim() : "";
            if (!name.isEmpty())
                return name;
            System.out.println("Naam khaali nahi ho sakta.");
        }
    }

    private static boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String a = sc.hasNextLine() ? sc.nextLine().trim().toLowerCase() : "n";
            if (a.equals("y") || a.equals("yes"))
                return true;
            if (a.equals("n") || a.equals("no"))
                return false;
            System.out.println("Sirf y ya n likho.");
        }
    }
}

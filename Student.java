import java.util.ArrayList;

/** Ek student aur uske saare grades (ArrayList me). */
public class Student {
    private final int id;
    private String name;
    private final ArrayList<Double> grades = new ArrayList<>();

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<Double> getGrades() {
        return grades;
    }

    public boolean hasGrades() {
        return !grades.isEmpty();
    }

    public void addGrade(double g) {
        grades.add(g);
    }

    /** index 1 se shuru (user ke liye). */
    public boolean removeGrade(int position) {
        if (position < 1 || position > grades.size())
            return false;
        grades.remove(position - 1);
        return true;
    }

    public double getAverage() {
        if (grades.isEmpty())
            return 0;
        double sum = 0;
        for (double g : grades)
            sum += g;
        return sum / grades.size();
    }

    public double getHighest() {
        if (grades.isEmpty())
            return 0;
        double max = grades.get(0);
        for (double g : grades)
            if (g > max)
                max = g;
        return max;
    }

    public double getLowest() {
        if (grades.isEmpty())
            return 0;
        double min = grades.get(0);
        for (double g : grades)
            if (g < min)
                min = g;
        return min;
    }

    /** Average ke hisaab se letter grade. */
    public String getLetterGrade() {
        if (grades.isEmpty())
            return "-";
        double a = getAverage();
        if (a >= 90)
            return "A+";
        if (a >= 80)
            return "A";
        if (a >= 70)
            return "B";
        if (a >= 60)
            return "C";
        if (a >= 50)
            return "D";
        return "F";
    }
}

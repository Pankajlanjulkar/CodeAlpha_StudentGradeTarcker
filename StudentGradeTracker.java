import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    ArrayList<Integer> grades;

    Student(String name) {
        this.name = name;
        this.grades = new ArrayList<>();
    }

    void addGrade(int grade) {
        grades.add(grade);
    }

    double getAverage() {
        if (grades.isEmpty()) return 0;
        int sum = 0;
        for (int g : grades) {
            sum += g;
        }
        return (double) sum / grades.size();
    }

    int getHighest() {
        int max = Integer.MIN_VALUE;
        for (int g : grades) {
            if (g > max) max = g;
        }
        return max;
    }

    int getLowest() {
        int min = Integer.MAX_VALUE;
        for (int g : grades) {
            if (g < min) min = g;
        }
        return min;
    }
}

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("=== Student Grade Tracker ===");
        while (true) {
            System.out.print("\nEnter student name (or type 'done' to finish): ");
            String name = scanner.nextLine();

            if (name.equalsIgnoreCase("done")) {
                break;
            }

            Student student = new Student(name);

            System.out.println("Enter grades for " + name + " (type -1 to stop): ");
            while (true) {
                System.out.print("Grade: ");
                int grade = scanner.nextInt();
                if (grade == -1) break;
                if (grade < 0 || grade > 100) {
                    System.out.println("Please enter a grade between 0 and 100.");
                    continue;
                }
                student.addGrade(grade);
            }
            scanner.nextLine(); // Consume leftover newline
            students.add(student);
        }

        // Display Summary Report
        System.out.println("\n=== Summary Report ===");
        for (Student s : students) {
            System.out.println("\nStudent: " + s.name);
            System.out.println("Grades: " + s.grades);
            System.out.printf("Average: %.2f\n", s.getAverage());
            System.out.println("Highest Grade: " + s.getHighest());
            System.out.println("Lowest Grade: " + s.getLowest());
        }

        scanner.close();
        System.out.println("\nProgram finished.");
    }
}

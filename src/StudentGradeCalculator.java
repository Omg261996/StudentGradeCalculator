package src;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Subject {
    String name;
    double marksOutOf10;

    Subject(String name, double marksOutOf10) {
        this.name = name;
        this.marksOutOf10 = marksOutOf10;
    }
}

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Student Grade Calculator ===");

        System.out.print("Enter student name: ");
        String studentName = sc.nextLine().trim();

        int numSubjects = 0;
        while (true) {
            System.out.print("How many subjects? ");
            String nInput = sc.nextLine().trim();
            try {
                numSubjects = Integer.parseInt(nInput);
                if (numSubjects <= 0) {
                    System.out.println("Please enter a positive number.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }
        }

        List<Subject> subjects = new ArrayList<>();
        for (int i = 1; i <= numSubjects; i++) {
            System.out.println("\nSubject " + i + ":");

            System.out.print("  Name: ");
            String sName = sc.nextLine().trim();
            if (sName.isEmpty()) {
                sName = "Subject-" + i;
            }

            double marks = -1;
            while (true) {
                System.out.print("  Marks (out of 10): ");
                String mInput = sc.nextLine().trim();
                try {
                    marks = Double.parseDouble(mInput);
                    if (marks < 0 || marks > 10) {
                        System.out.println("  Marks must be between 0 and 10. Try again.");
                        continue;
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("  Invalid number. Try again.");
                }
            }

            subjects.add(new Subject(sName, marks));
        }

        double totalObtained = 0;
        double totalPossible = numSubjects * 10.0;

        System.out.println("\n=== Result for " + studentName + " ===");
        for (Subject s : subjects) {
            System.out.printf("  %s : %.2f / 10%n", s.name, s.marksOutOf10);
            totalObtained += s.marksOutOf10;
        }

        double percentage = (totalObtained / totalPossible) * 100.0;
        System.out.printf("%nTotal: %.2f / %.2f%n", totalObtained, totalPossible);
        System.out.printf("Percentage: %.2f%%%n", percentage);

        String grade = percentageToGrade(percentage);
        System.out.println("Grade: " + grade);

        sc.close();
    }

    private static String percentageToGrade(double p) {
        if (p >= 90) return "A+";
        if (p >= 80) return "A";
        if (p >= 70) return "B";
        if (p >= 60) return "C";
        if (p >= 50) return "D";
        return "F";
    }
}

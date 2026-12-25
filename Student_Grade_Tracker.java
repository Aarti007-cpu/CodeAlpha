
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Student_Grade_Tracker {

    static class student {

        String name;
        double maths;
        double science;
        double english;

        student(String name, double maths, double science, double english) {
            this.name = name;
            this.maths = maths;
            this.science = science;
            this.english = english;
        }

        //method
        double getTotal() {
            return maths + science + english;
        }

        double getpercent() {
            return getTotal() / 3.0;
        }

        String getGrade() {
            double pct = getpercent();
            if (pct >= 90) {
                return "A+";
            }
            if (pct >= 80) {
                return "A";
            }
            if (pct >= 70) {
                return "B";
            }
            if (pct >= 60) {
                return "C";
            }
            if (pct >= 50) {
                return "D";
            }
            return "F";
        }

        boolean isPassed() {
            return getpercent() >= 40.0;
        }

    }

    //ArrayList--->>Add,search etc
    private static final ArrayList<student> students = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("=====================================================");
            System.out.println("                     Student Grade Tracker                           ");
            System.out.println("=======================================================");
            System.out.println("1.Add student");
            System.out.println("2.View Report");
            System.out.println("3.Search Student");
            System.out.println("4.Exit");
            System.out.print("Choose an option between 1-4:");

            int choice = readInt();
            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    viewReport();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    System.out.println("Existing Student Grade Tracker.GoodByee...!!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice.please enter number between 1-4.");
            }

        }
    }

    private static void addStudent() {
        System.out.println("Enter Student name: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            name = "Student" + (students.size() + 1);
        }
        double maths = readMarks("Maths");
        double science = readMarks("Science");
        double english = readMarks("english");

        students.add(new student(name, maths, science, english));
        {
            System.out.println("Student " + name + " Added Successfully..!!");

        }
    }

    private static int readInt() {
        while (!sc.hasNextInt()) {
            System.out.println("Invalid Input.Enter a number:");
            sc.nextLine();
        }
        int val = sc.nextInt();
        sc.nextLine();
        return val;

    }

    private static double readMarks(String subject) {
        while (true) {

            System.out.println(" " + subject + " marks(0-100):");
            if (Student_Grade_Tracker.sc.hasNextDouble()) {
                double marks = Student_Grade_Tracker.sc.nextDouble();
                sc.nextLine();
                if (marks >= 0 && marks <= 100) {
                    return marks;
                }
                System.out.println("Marks must be between 0 to 100.");
            } else {
                System.out.println("Invalid marks entered.Please entered numeric value");
            }

        }
    }

    private static void searchStudent() {
        if (students.isEmpty()) {
            System.out.println("No students in Tracker yet.");
            return;
        }
        System.out.println("\nEnter Student name to search");
        String query = sc.nextLine().trim();

        boolean found = false;
        //traverse to each student
        for (student s : students) {
            if (s.name.equalsIgnoreCase(query)) {

                System.out.println("\n------ Student Details -------");

                System.out.printf("Name         : %s%n", s.name);

                System.out.printf("Maths        : %.1f%n", s.maths);
                System.out.printf("Science      : %.1f%n", s.science);
                System.out.printf("English      : %.1f%n", s.english);

                System.out.printf("Total Marks  : %.1f/300.0%n", s.getTotal());
                System.out.printf("Percentage   : %.2f%%%n", s.getpercent());

                System.out.printf("Grade        : %s%n", s.getGrade());

                System.out.printf("Status       : %s%n",
                        s.isPassed() ? "PASS" : "FAIL");

                found = true;
            }
        }
        if (!found) {
            System.out.println("No student found with the name" + query + ".");
        }

    }

    private static void viewReport() {
        if (students.isEmpty()) {
            System.out.println("No student added yet.Please add Student first.");
            return;
        }
        ArrayList<student> ranked = new ArrayList<>(students);
        ranked.sort(Comparator.comparingDouble(student::getTotal).reversed());
        double totalPercentageSum = 0;
        int passCount = 0;
        int failCount = 0;

        System.out.println("==================================================================================");
        System.out.println("                                SUMMARY REPORT                                                      ");
        System.out.println("===================================================================================");
        System.out.printf("%-6s %-18s %7s %8s %8s %8s %8s %6s %8s%n",
                "Rank", "name", "Maths", "Science", "English", "Total", "Percentage", "Grade", "Status");
        System.out.println("------------------------------------------------------------------------------------");

        for (int i = 0; i < ranked.size(); i++) {
            student s = ranked.get(i);
            double percentage = s.getpercent();
            totalPercentageSum += percentage;

            if (s.isPassed()) {
                passCount++;
            } else {
                failCount++;
            }

            System.out.printf("%-6s %-18s %7.1f %8.1f %8.1f %8.1f %7.2f%% %6s %8s%n",
                    "Rank" + (i + 1),
                    s.name,
                    s.maths,
                    s.science,
                    s.english,
                    s.getTotal(),
                    s.getpercent(),
                    s.getGrade(),
                    s.isPassed() ? "PASS" : "FAIL");
        }
        student Topper = ranked.get(0);
        student Lower = ranked.get(ranked.size() - 1);
        double Average = totalPercentageSum / ranked.size();
        double passPercentage = (passCount * 100.0) / ranked.size();
        System.out.println("--------------------------------------------------");
        System.out.printf("Total Student  :%d%n", ranked.size());
        System.out.printf("Class Average  :%.2f%%%n", Average);
        System.out.printf("Highest Score   : %.1f/300 (%.2f%%) - %s%n", Topper.getTotal(), Topper.getpercent(), Topper.name);
        System.out.printf("Lowest Score    : %.1f/300 (%.2f%%) - %s%n", Lower.getTotal(), Lower.getpercent(), Lower.name);
        System.out.printf("Pass  :%d%n", passCount);
        System.out.printf("Fail :%d%n", failCount);
        System.out.printf("Pass Percentage   :%.2f%%%n", passPercentage);

    }
}

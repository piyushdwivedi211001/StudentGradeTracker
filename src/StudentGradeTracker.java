import java.util.ArrayList;
import java.util.Scanner;



    public  class StudentGradeTracker {

        static ArrayList<Student> students = new ArrayList<>();
        static Scanner sc = new Scanner(System.in);

        public static void main(String[] args) {

            int choice;

            do {
                System.out.println("\n ....Student Grade Tracker .....");
                System.out.println("1. Add Student");
                System.out.println("2. View All Students");
                System.out.println("3. Calculate Average");
                System.out.println("4. Show Highest & Lowest Marks");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");

                choice = sc.nextInt();
                sc.nextLine(); // clear buffer

                switch (choice) {

                    case 1:
                        addStudent();
                        break;

                    case 2:
                        viewStudents();
                        break;

                    case 3:
                        calculateAverage();
                        break;

                    case 4:
                        showHighestLowest();
                        break;

                    case 5:
                        System.out.println("exit..");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 5);
        }

        static void addStudent() {
            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter marks: ");
            int marks = sc.nextInt();
            sc.nextLine();

            students.add(new Student(name, marks));
            System.out.println("Student added successfully!");
        }

        static void viewStudents() {
            if (students.isEmpty()) {
                System.out.println("No students available.");
                return;
            }

            System.out.println("\n--- Student List ---");
            for (Student s : students) {
                System.out.println("Name: " + s.name + " | Marks: " + s.marks);
            }
        }

        static void calculateAverage() {
            if (students.isEmpty()) {
                System.out.println("No data available.");
                return;
            }

            int total = 0;

            for (Student s : students) {
                total += s.marks;
            }

            double average = (double) total / students.size();
            System.out.println("Average Marks: " + average);
        }

        static void showHighestLowest() {
            if (students.isEmpty()) {
                System.out.println("No data available.");
                return;
            }

            int highest = students.get(0).marks;
            int lowest = students.get(0).marks;

            for (Student s : students) {
                if (s.marks > highest)
                    highest = s.marks;

                if (s.marks < lowest)
                    lowest = s.marks;
            }

            System.out.println("Highest Marks: " + highest);
            System.out.println("Lowest Marks: " + lowest);
        }
    }


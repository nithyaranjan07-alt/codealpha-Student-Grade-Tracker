import java.util.*;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> marks = new ArrayList<>();

        while (true) {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Mark");
            System.out.println("2. Show Report");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter mark: ");
                    int m = sc.nextInt();
                    marks.add(m);
                    System.out.println("Mark added!");
                }

                case 2 -> {
                    if (marks.isEmpty()) {
                        System.out.println("No marks added yet!");
                        break;
                    }

                    int sum = 0, max = marks.get(0), min = marks.get(0);

                    for (int m : marks) {
                        sum += m;
                        if (m > max) max = m;
                        if (m < min) min = m;
                    }

                    double avg = (double) sum / marks.size();

                    System.out.println("\n===== REPORT =====");
                    System.out.println("Marks: " + marks);
                    System.out.println("Average: " + avg);
                    System.out.println("Highest: " + max);
                    System.out.println("Lowest: " + min);
                }

                case 3 -> {
                    System.out.println("Thank you! Exiting...");
                    return;
                }

                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
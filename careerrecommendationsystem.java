import java.util.Scanner;

public class CareerRecommendationSystem {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        int studentCount = 5;

        while (studentCount > 0) {

            System.out.print("Enter GPA: ");
            double gpa = s.nextDouble();

            if (gpa >= 3.5) {
                System.out.println("Recommendation a Research or Higher Studies");
            } else {
                System.out.println("Recommendation on Industry-Oriented Career");
            }

            studentCount--;
        }
        sc.close();
    }
}

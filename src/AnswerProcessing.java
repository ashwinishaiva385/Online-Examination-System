
import java.util.Scanner;

public class AnswerProcessing {

    int[] studentAnswers = new int[5];

    public void acceptAnswers() {

        Scanner sc = new Scanner(System.in);

        System.out.println("\nANSWER PROCESSING");
        System.out.println("Enter your answers (A, B, C or D)");

        for (int i = 0; i < studentAnswers.length; i++) {

            System.out.print("Answer for Question " + (i + 1) + ": ");

            String answer = sc.nextLine().trim().toUpperCase();

            if (answer.equals("A")) {
                studentAnswers[i] = 0;
            } else if (answer.equals("B")) {
                studentAnswers[i] = 1;
            } else if (answer.equals("C")) {
                studentAnswers[i] = 2;
            } else if (answer.equals("D")) {
                studentAnswers[i] = 3;
            } else {
                studentAnswers[i] = -1;
            }
        }

        System.out.println("\nAnswers recorded successfully!");
    }
}

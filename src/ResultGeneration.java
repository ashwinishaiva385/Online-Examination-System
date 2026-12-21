
public class ResultGeneration {

    public void displayResult(int correctCount,
                              int incorrectCount,
                              int unansweredCount,
                              int totalMarks) {

        System.out.println("\n===== FINAL EXAMINATION RESULT =====");

        System.out.println("Correct Answers: " + correctCount);
        System.out.println("Incorrect Answers: " + incorrectCount);
        System.out.println("Unanswered Questions: " + unansweredCount);
        System.out.println("Total Marks: " + totalMarks + " / 5");

        if (totalMarks >= 2) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }

        System.out.println("====================================");
    }
}

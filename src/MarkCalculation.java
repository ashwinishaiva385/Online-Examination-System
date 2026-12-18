
public class MarkCalculation {

    int correctCount = 0;
    int incorrectCount = 0;
    int unansweredCount = 0;
    int totalMarks = 0;

    public void calculateMarks(int[] studentAnswers,
                               int[] correctAnswers) {

        for (int i = 0; i < correctAnswers.length; i++) {

            if (studentAnswers[i] == -1) {
                unansweredCount++;
            }
            else if (studentAnswers[i] == correctAnswers[i]) {
                correctCount++;
            }
            else {
                incorrectCount++;
            }
        }

        totalMarks = correctCount;

        System.out.println("\nEXAMINATION MARKS");
        System.out.println("Correct Answers: " + correctCount);
        System.out.println("Incorrect Answers: " + incorrectCount);
        System.out.println("Unanswered Questions: " + unansweredCount);
        System.out.println("Total Marks: " + totalMarks);
    }
}

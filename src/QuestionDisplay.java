
public class QuestionDisplay {

    // Stores five questions
    String[] questions = {
        "Which language is used for Android development?",
        "Who developed Java?",
        "Which is not a programming language?",
        "What is the extension of a Java file?",
        "Which keyword is used to create an object in Java?"
    };

    // Stores four options for each question
    String[][] options = {
        {"Java", "HTML", "CSS", "SQL"},
        {"James Gosling", "Dennis Ritchie", "Bjarne Stroustrup", "Guido"},
        {"Java", "Python", "HTML", "C++"},
        {".txt", ".java", ".class", ".exe"},
        {"class", "static", "new", "void"}
    };

    // Stores correct answer indexes
    int[] correctAnswers = {0, 0, 2, 1, 2};

    // Displays questions one by one
    public void displayQuestions() {

        for (int i = 0; i < questions.length; i++) {

            System.out.println("\nQuestion " + (i + 1));
            System.out.println(questions[i]);

            for (int j = 0; j < 4; j++) {
                System.out.println((char)('A' + j) + ". " + options[i][j]);
            }
        }
    }
}

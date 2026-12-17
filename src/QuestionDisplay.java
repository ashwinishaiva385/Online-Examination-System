
public class QuestionDisplay {

    String[] questions = {
        "Which language is used for Android development?",
        "Who developed Java?",
        "Which is not a programming language?",
        "What is the extension of a Java file?",
        "Which keyword is used to create an object in Java?"
    };

    String[][] options = {
        {"Java", "HTML", "CSS", "SQL"},
        {"James Gosling", "Dennis Ritchie", "Bjarne Stroustrup", "Guido"},
        {"Java", "Python", "HTML", "C++"},
        {".txt", ".java", ".class", ".exe"},
        {"class", "static", "new", "void"}
    };

    int[] correctAnswers = {0, 0, 2, 1, 2};

    public void displayQuestions() {

        int totalQuestions = questions.length;

        System.out.println("ONLINE EXAMINATION");
        System.out.println("Total Questions: " + totalQuestions);

        for (int i = 0; i < totalQuestions; i++) {

            System.out.println("\nQuestion " + (i + 1)
                    + " of " + totalQuestions);

            System.out.println(questions[i]);

            for (int j = 0; j < 4; j++) {
                System.out.println((char) ('A' + j)
                        + ". " + options[i][j]);
            }
        }

        System.out.println("\nAll questions displayed successfully!");
        System.out.println("End of Question Display.");
    }
}


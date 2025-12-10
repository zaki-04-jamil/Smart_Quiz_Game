import java.util.Scanner;

/*
========================================================
          SMART QUIZ GAME - JAVA CONSOLE APP
========================================================
  Author   : ZAKIYAA
  Version  : 1.0
  Type     : Interactive Console Application
  Features :
   - 10 MCQ Questions
   - Live Score System
   - Instant Result
   - Replay Option
========================================================
*/

public class SmartQuizGame {

    static Scanner sc = new Scanner(System.in);

    static String[] questions = {
            "1. Which language is used for Android Development?",
            "2. Which keyword is used to inherit a class in Java?",
            "3. What is the size of int in Java?",
            "4. Which company created Java?",
            "5. Which collection allows duplicate values?",
            "6. What is JVM?",
            "7. Which symbol is used for comments in Java?",
            "8. Which method is the entry point of Java program?",
            "9. Which is not an OOPS concept?",
            "10. Which loop runs at least once?"
    };

    static String[][] options = {
            {"A. Python", "B. Java", "C. C++", "D. Ruby"},
            {"A. super", "B. this", "C. extends", "D. implement"},
            {"A. 2 bytes", "B. 4 bytes", "C. 8 bytes", "D. 1 byte"},
            {"A. Google", "B. Microsoft", "C. Sun Microsystems", "D. Apple"},
            {"A. Set", "B. Map", "C. List", "D. Tree"},
            {"A. Java Virtual Machine", "B. Java Variable Method", "C. Joint Virtual Model", "D. None"},
            {"A. //", "B. ##", "C. <!-- -->", "D. **"},
            {"A. start()", "B. init()", "C. main()", "D. run()"},
            {"A. Encapsulation", "B. Inheritance", "C. Compilation", "D. Polymorphism"},
            {"A. for", "B. while", "C. do-while", "D. foreach"}
    };

    static char[] answers = {'B','C','B','C','C','A','A','C','C','C'};

    public static void main(String[] args) {

        while (true) {
            int score = 0;

            System.out.println("\n========================================");
            System.out.println("        WELCOME TO SMART QUIZ GAME");
            System.out.println("========================================");

            for (int i = 0; i < questions.length; i++) {
                System.out.println("\n" + questions[i]);

                for (String opt : options[i]) {
                    System.out.println(opt);
                }

                System.out.print("Enter your Answer (A/B/C/D): ");
                char userAns = sc.next().toUpperCase().charAt(0);

                if (userAns == answers[i]) {
                    System.out.println("✅ Correct Answer!");
                    score++;
                } else {
                    System.out.println("❌ Wrong Answer! Correct is: " + answers[i]);
                }
            }

            System.out.println("\n========================================");
            System.out.println("              QUIZ RESULT");
            System.out.println("========================================");
            System.out.println("Your Score : " + score + " / " + questions.length);

            if (score >= 8) System.out.println("🏆 Excellent Performance!");
            else if (score >= 5) System.out.println("👍 Good Job!");
            else System.out.println("😅 Keep Practicing!");

            System.out.print("\nDo you want to play again? (Yes/No): ");
            String choice = sc.next();

            if (!choice.equalsIgnoreCase("yes")) {
                System.out.println("\nThank You for Playing!");
                break;
            }
        }
    }
}

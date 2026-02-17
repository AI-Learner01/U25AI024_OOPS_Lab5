import java.util.Scanner;

public class Quiz {

    enum Result {
        CORRECT, WRONG, UNANSWERED
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char[] correctAnswers = {'C','A','B','D','B','C','C','A'};
        char[] submittedAnswers = new char[8];
        System.out.println("Enter answers :");
        for (int i = 0; i < 8; i++) 
        {
            submittedAnswers[i] = sc.next().charAt(0);
        }
        int correctCount = 0;
        int wrongCount = 0;
        int unansweredCount = 0;

        for (int i = 0; i < 8; i++) {
            char submitted = submittedAnswers[i];
            char correct = correctAnswers[i];
            Result result;

            if (submitted == 'X') 
            {
                result = Result.UNANSWERED;
                unansweredCount++;
            } 
            else if (submitted == correct) 
            {
                result = Result.CORRECT;
                correctCount++;
            } 
            else 
            {
                result = Result.WRONG;
                wrongCount++;
            }

            System.out.println((i + 1) + " " + submitted + " " + correct + " " + result);
        }

        System.out.println();
        System.out.println("No. of correct answers: " + correctCount);
        System.out.println("No: of wrong answers. " + wrongCount);
        System.out.println("No of questions unanswered: " + unansweredCount);
    }
}

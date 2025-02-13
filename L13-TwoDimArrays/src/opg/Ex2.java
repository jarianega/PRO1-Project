package opg;

import java.util.Arrays;
import java.util.Random;

public class Ex2 {
    public static void main(String[] args) {
        int students = 8;
        int questions = 10;
        char[][] multipleChoiceTest = new char[students][questions];
        Random answers = new Random();

        for (int row = 0; row < multipleChoiceTest.length; row++) {
            for (int col = 0; col < multipleChoiceTest[row].length; col++) {
                multipleChoiceTest[row][col] = (char) answers.nextInt(65, 69);
                System.out.print(multipleChoiceTest[row][col]);
            }
            System.out.println();
        }

        System.out.println();

        char[] correctAnswers = {'A', 'C', 'D', 'A', 'D', 'B', 'A', 'A', 'B', 'A'};
        System.out.println(correctAnswers);

        int[] studentCorrectAnswers = new int[students];
        for (int row = 0; row < students; row++) {
            int correct = 0;
            for (int col = 0; col < questions; col++) {
                if (multipleChoiceTest[row][col] == correctAnswers[col]) {
                    correct++;
                }
                studentCorrectAnswers[row] = correct;
            }
        }
        System.out.println(Arrays.toString(studentCorrectAnswers));

        int[] questionCorrectAnswers = new int[questions];
        for(int col = 0; col < questions; col++){
            int correct = 0;
            for(int row = 0; row < students; row++){
                if(multipleChoiceTest[row][col] == correctAnswers[col]){
                    correct++;
                }
            }
            questionCorrectAnswers[col] = correct;
        }
        System.out.println(Arrays.toString(questionCorrectAnswers));
    }
}

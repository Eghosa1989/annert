import java.util.Random;
import java.util.Scanner;

public class Q2_Jeffrey_Elaiho {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        int choice;

        do {
            System.out.println("\nMain menu");
            System.out.println("1: Addition");
            System.out.println("2: Subtraction");
            System.out.println("3: Multiplication");
            System.out.println("4: Division");
            System.out.println("5: Exit");
            System.out.print("Enter a choice: ");

            choice = input.nextInt();

            if (choice >= 1 && choice <= 4) {
                int num1 = rand.nextInt(10);
                int num2 = rand.nextInt(10);
                int correctAnswer = 0;

                switch (choice) {
                    case 1:
                        correctAnswer = num1 + num2;
                        System.out.print("What is " + num1 + " + " + num2 + "? ");
                        break;

                    case 2:
                        if (num1 < num2) {
                            int temp = num1;
                            num1 = num2;
                            num2 = temp;
                        }
                        correctAnswer = num1 - num2;
                        System.out.print("What is " + num1 + " - " + num2 + "? ");
                        break;

                    case 3:
                        correctAnswer = num1 * num2;
                        System.out.print("What is " + num1 + " * " + num2 + "? ");
                        break;

                    case 4:
                        while (num2 == 0) {
                            num2 = rand.nextInt(10);
                        }
                        correctAnswer = num1 / num2;
                        System.out.print("What is " + num1 + " / " + num2 + "? ");
                        break;
                }

                int userAnswer = input.nextInt();

                if (userAnswer == correctAnswer) {
                    System.out.println("Correct!");
                } else {
                    System.out.println("Your answer is wrong. The correct answer is " + correctAnswer);
                }
            }

        } while (choice != 5);

        input.close();
    }
}

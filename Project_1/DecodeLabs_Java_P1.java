package Project_1;

import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class DecodeLabs_Java_P1 {
    public static void main(String args[]) {
        Random random = new Random();
        int user_guess;
        Scanner sc = new Scanner(System.in);
        char play_again_choice;

        do {
            int total_Guess = 5;
            int remaining_guess = total_Guess;
            int computer_guess = random.nextInt(100) + 1;
            try {
                while (remaining_guess > 0) {
                    System.out.println("ENTER YOUR GUESS:" + "|| Remaining Guesses:" + remaining_guess);
                    user_guess = sc.nextInt();

                    if (user_guess <= 0 || user_guess > 100) {
                        System.out.println("Enter number between 1-100");
                        continue;
                    }

                    if (user_guess > computer_guess) {
                        System.out.println("Too High ");
                        remaining_guess--;
                    } else if (user_guess < computer_guess) {
                        System.out.println("Too Low ");
                        remaining_guess--;
                    } else {
                        System.out.println("You Win");
                        break;
                    }
                }

            } catch (InputMismatchException e) {
                System.out.println("Enter Only Integers In Response");
                sc.next();
            }

            if (remaining_guess == 0) {
                System.out.println("You Lost the number was: " + computer_guess);
            }

            System.out.println("Want to Play Again[y/n]?");
            play_again_choice = sc.next().charAt(0);
        } while (play_again_choice == 'y' || play_again_choice == 'Y');

        sc.close();
        System.out.print("Game Over");

    }

}

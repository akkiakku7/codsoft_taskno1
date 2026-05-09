import java.util.Random;
import java.util.Scanner;
public class Task1 {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int number = random.nextInt(100) + 1;
        System.out.println("Guess number between 1 and 100");
        while (true) {
            System.out.print("Enter guess: ");
            int guess = sc.nextInt();
            if (guess == number) {
                System.out.println("Correct!");
                break;
            }
            else if (guess > number) {
                System.out.println("Too high!");
            }
            else {
                System.out.println("Too low!");
            }
        }
    }
}
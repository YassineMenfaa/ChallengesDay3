import java.util.Scanner;

public class GuessNumber {

    public void Guess(Scanner input){

        System.out.println("Guess a random number between 1 and 10");

        int guess = 7;
        int num;

        do {
            System.out.println("Your Guess :");
            num = input.nextInt();

            if ( guess < num) {
                System.out.println(" You guess a higher number ");
            } else if ( guess > num ){
                System.out.println(" You guess a lower number");
            }
        } while ( guess != num );

        System.out.println(" Yes, you guess the correct number ! " + num);


    }

}

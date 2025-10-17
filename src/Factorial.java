import java.sql.SQLOutput;
import java.util.Scanner;

public class Factorial {

    public void Fct(Scanner input){

        System.out.println("Enter un entier positif : ");
        int num = input.nextInt();

        if ( num < 0 ){
            System.out.println("Error : Le nombre doit être positif. ");
            return;
        }

        long factorial = 1;

        for (int i = 1; i <= num ; i++ ){

            factorial *= i;

        }
        System.out.println("Le factorial de " + num + " est : " + factorial);


    }
}

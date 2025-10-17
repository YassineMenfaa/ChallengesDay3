import java.sql.SQLOutput;
import java.util.Scanner;

public class WeekDay {

    public void Days(){

        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number from 1 to 7 : ");

        int Day = input.nextInt();

        switch(Day){
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
        }
    input.close();

    }
}

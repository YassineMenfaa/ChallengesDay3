import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

//        OddNumber odd = new OddNumber();
//        odd.EvenOdd();

//        Concatenation cc = new Concatenation();
//        cc.Concatenate();

//        Temperature tm = new Temperature();
//        tm.celsiusTemperature();

//            WeekDay wd = new WeekDay();
//            wd.Days();

//            Multiplication mp = new Multiplication();
//            mp.Mutip();

//        Factorial fc = new Factorial();
//        fc.Fct(input);

        GuessNumber gn = new GuessNumber();
        gn.Guess(input);

        input.close();
        }
    }
package hi.com;
import java.util.Scanner;

public class ok {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        System.out.println("enter your first num.");
        int num1 = Integer.parseInt(reader.nextLine());
        System.out.println("enter your operator. (+,-,*,/)");
        String op = reader.nextLine();
        System.out.println("enter your second num.");
        int num2 = Integer.parseInt(reader.nextLine());
        System.out.println("result:");
        calculate(op,num1,num2);

    }

    public static void calculate(String op, int num1, int num2){
        switch (op){
            case "+":
                System.out.println(num1+num2);
                break;
            case "-":
                System.out.println(num1-num2);
                break;
            case "*":
                System.out.println(num1*num2);
                break;
            case "/":
                if (num2 == 0){
                    System.out.println("cannot divide by zero.");
                }
                else{
                    System.out.println(num1/num2);
                }
                break;
            default:
                System.out.println("enter a valid operator.");

        }
    }

}

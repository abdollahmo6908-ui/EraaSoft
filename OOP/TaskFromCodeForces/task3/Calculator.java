import java.util.Scanner;

public class Calculator {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("welcome , please Enter two number");
        int number1 = sc.nextInt();
        int number2 = sc.nextInt();
        Operation op1 = new Operation();
        System.out.println(op1.summation(number1 , number2));
        System.out.println(op1.multiplication(number1 , number2));
        System.out.println(op1.subtraction(number1 , number2));
    }
}
class Operation{
    public int summation(int number1 , int number2){
        return number1 + number2;
    }
    int multiplication(int number1 , int number2){
        return number1 * number2;
    }
    int subtraction(int number1 , int number2){
        return number1 - number2;
    }
}
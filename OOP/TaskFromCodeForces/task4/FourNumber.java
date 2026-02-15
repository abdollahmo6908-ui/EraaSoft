import java.util.Scanner;

public class FourNumber {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome , Enter four Number");
        int number1 = sc.nextInt();
        int number2 = sc.nextInt();
        int number3 = sc.nextInt();
        int number4 = sc.nextInt();
        Difference d1 = new Difference();
        System.out.println(d1.operation(number1 ,number2 ,number3 ,number4));
    }
}
class Difference{
    int operation(int number1 ,int number2 ,int number3,int number4){
        return (number1*number2) - (number3 * number4);
    }
}

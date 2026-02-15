import java.util.Scanner;

public class LastDigit {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three number");
        double n1 = sc.nextDouble();
        double n2 = sc.nextDouble();
        Summation s1 = new Summation();
        System.out.println(s1.lastDigit(n1,n2));
    }
}
class Summation{
    public int lastDigit(double n , double b){
        int last1 = (int)n%10 ;
        int last2 = (int)b%10 ;
        return last1+last2;
    }
}
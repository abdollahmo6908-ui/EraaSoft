import java.util.Scanner;

public class Type {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long l = sc.nextLong();
        char c = sc.next().charAt(0);
        float f = sc.nextFloat();
        double d = sc.nextDouble();
        NewLine line = new NewLine(n,l,c,f,d);
    }
}
class NewLine{
    NewLine(int n , long l , char c , float f , double d ){
        System.out.println(n);
        System.out.println(l);
        System.out.println(c);
        System.out.println(f);
        System.out.println(d);
    }
}
import java.util.Scanner;

public class Print {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name");
        String name = sc.next();
        Say p1 = new Say(name);
    }
}
class Say{
    Say(String name){
        System.out.println("hello , " + name);
    }
}
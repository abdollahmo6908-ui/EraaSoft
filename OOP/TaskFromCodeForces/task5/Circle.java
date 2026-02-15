import java.util.Scanner;

public class Circle {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of radius");
        int radius = sc.nextInt();
        Area area = new Area();
        area.operation(radius);
    }
}
class Area{
    public void operation(int radius){
        if (radius >0 && radius <= 100){
            System.out.println(Math.PI*radius*radius);
        }else {
            System.out.println("Enter number between 1 to 100");
        }
    }
}
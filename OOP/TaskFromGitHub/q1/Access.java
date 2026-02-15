//Please Create App that accept id , name and age of Student and print them (with oop)
import java.util.Scanner;

public class Access {
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        int id = sc.nextInt();
        String name = sc.next();
        int age = sc.nextInt();
        Student s1 = new Student(id , name ,age);
    }
}
class Student{
    private int id = 1;
    private String name ="Abdullah";
    private int age =18;
    private boolean acs = true;
    Student(int id , String name , int age){
        if (id==1 && name.equals("Abdullah") && age==18){
            System.out.println(acs);
        }else {
            System.out.println("please Enter The correct Account");
        }
    }
}